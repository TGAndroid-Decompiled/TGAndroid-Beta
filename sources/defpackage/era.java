package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
public final class era {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    public era(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        sca scaVar = new sca((byte) 18, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        pe peVar = null;
        short s = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i2 = this.d;
            if ((i2 != 2 || (inetAddress instanceof Inet4Address)) && (i2 != 3 || (inetAddress instanceof Inet6Address))) {
                int i3 = s + this.e;
                pe peVar2 = new pe(i3, (byte) 17);
                arrayList.add(new dra(scaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, peVar, peVar2));
                peVar = peVar2;
                s = i3;
            }
        }
        scaVar.c = arrayList;
        scaVar.b = new CountDownLatch(((ArrayList) scaVar.c).size());
        ArrayList arrayList2 = (ArrayList) scaVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((dra) obj).start();
        }
        ((CountDownLatch) scaVar.b).await();
        Socket socket = (Socket) scaVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) scaVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new y7g(44, "No viable interface to connect");
    }
}
