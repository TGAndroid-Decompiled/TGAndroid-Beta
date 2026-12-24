package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
public final class k7b {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    public k7b(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        qra qraVar = new qra((byte) 16, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        re reVar = null;
        short s = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i2 = this.d;
            if ((i2 != 2 || (inetAddress instanceof Inet4Address)) && (i2 != 3 || (inetAddress instanceof Inet6Address))) {
                int i3 = s + this.e;
                re reVar2 = new re(i3, (byte) 15);
                arrayList.add(new j7b(qraVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, reVar, reVar2));
                reVar = reVar2;
                s = i3;
            }
        }
        qraVar.c = arrayList;
        qraVar.b = new CountDownLatch(((ArrayList) qraVar.c).size());
        ArrayList arrayList2 = (ArrayList) qraVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((j7b) obj).start();
        }
        ((CountDownLatch) qraVar.b).await();
        Socket socket = (Socket) qraVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) qraVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new umd(44, "No viable interface to connect");
    }
}
