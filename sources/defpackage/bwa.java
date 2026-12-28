package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
public final class bwa {
    public final SocketFactory a;
    public final sa b;
    public final short c;
    public final int d;
    public final short e;

    public bwa(SocketFactory socketFactory, sa saVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = saVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        ewf ewfVar = new ewf((byte) 17, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        ne neVar = null;
        short s = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i2 = this.d;
            if ((i2 != 2 || (inetAddress instanceof Inet4Address)) && (i2 != 3 || (inetAddress instanceof Inet6Address))) {
                int i3 = s + this.e;
                ne neVar2 = new ne(i3, (byte) 16);
                arrayList.add(new awa(ewfVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, neVar, neVar2));
                neVar = neVar2;
                s = i3;
            }
        }
        ewfVar.c = arrayList;
        ewfVar.b = new CountDownLatch(((ArrayList) ewfVar.c).size());
        ArrayList arrayList2 = (ArrayList) ewfVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((awa) obj).start();
        }
        ((CountDownLatch) ewfVar.b).await();
        Socket socket = (Socket) ewfVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) ewfVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new kwf(44, "No viable interface to connect");
    }
}
