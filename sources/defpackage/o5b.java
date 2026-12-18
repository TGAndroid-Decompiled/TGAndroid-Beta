package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
public final class o5b {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    public o5b(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        zpa zpaVar = new zpa((byte) 16, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        rd rdVar = null;
        short s = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i2 = this.d;
            if ((i2 != 2 || (inetAddress instanceof Inet4Address)) && (i2 != 3 || (inetAddress instanceof Inet6Address))) {
                int i3 = s + this.e;
                rd rdVar2 = new rd(i3, (byte) 15);
                arrayList.add(new n5b(zpaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, rdVar, rdVar2));
                rdVar = rdVar2;
                s = i3;
            }
        }
        zpaVar.c = arrayList;
        zpaVar.b = new CountDownLatch(((ArrayList) zpaVar.c).size());
        ArrayList arrayList2 = (ArrayList) zpaVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((n5b) obj).start();
        }
        ((CountDownLatch) zpaVar.b).await();
        Socket socket = (Socket) zpaVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) zpaVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new fkd(44, "No viable interface to connect");
    }
}
