package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class go0 implements Runnable {
    public final byte a;
    public final qic b;

    public go0(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(null);
                return;
            case 1:
                qicVar.a(null);
                return;
            case 2:
                ol.d3(new go0(qicVar, (byte) 1));
                return;
            case 3:
                x71.i0 = false;
                long n0 = x71.n0(qe4.k(4), 5);
                long n02 = x71.n0(qe4.k(4), 4);
                long n03 = x71.n0(qe4.k(100), 0) + x71.n0(qe4.k(0), 0);
                long n04 = x71.n0(qe4.k(101), 0) + x71.n0(qe4.k(2), 0);
                long n05 = x71.n0(qe4.k(5), 1) + x71.n0(qe4.k(3), 1);
                long n06 = x71.n0(qe4.k(3), 2);
                long n07 = x71.n0(qe4.k(4), 3) + x71.n0(new File(qe4.k(4), "acache"), 0);
                long n08 = x71.n0(qe4.k(1), 0);
                long n09 = x71.n0(qe4.k(6), 0);
                long n010 = x71.n0(ol.P0(), 1);
                boolean z = d21.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + x71.n0(qe4.k(5), 2) + n06 + n07 + n09 + n010;
                x71.k0 = Long.valueOf(n011);
                x71.j0 = System.currentTimeMillis();
                if (!x71.i0) {
                    ol.d3(new cf(qicVar, n011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 5:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 6:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 7:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 8:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 9:
                qicVar.a(null);
                return;
            case 10:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 11:
                if (qicVar != null) {
                    qicVar.a(null);
                    return;
                }
                return;
            case 12:
                qicVar.a(new f5b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                qicVar.a(Boolean.TRUE);
                return;
            case 14:
                qicVar.a(LaunchActivity.S());
                return;
            case 15:
                qicVar.a("Wallet engine is closed");
                return;
            case 16:
                qicVar.a(null);
                return;
            default:
                qicVar.a(null);
                return;
        }
    }
}
