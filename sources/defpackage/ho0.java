package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class ho0 implements Runnable {
    public final byte a;
    public final qic b;

    public ho0(qic qicVar, byte b) {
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
                pl.e3(new ho0(qicVar, (byte) 1));
                return;
            case 3:
                y71.i0 = false;
                long n0 = y71.n0(qe4.k(4), 5);
                long n02 = y71.n0(qe4.k(4), 4);
                long n03 = y71.n0(qe4.k(100), 0) + y71.n0(qe4.k(0), 0);
                long n04 = y71.n0(qe4.k(101), 0) + y71.n0(qe4.k(2), 0);
                long n05 = y71.n0(qe4.k(5), 1) + y71.n0(qe4.k(3), 1);
                long n06 = y71.n0(qe4.k(3), 2);
                long n07 = y71.n0(qe4.k(4), 3) + y71.n0(new File(qe4.k(4), "acache"), 0);
                long n08 = y71.n0(qe4.k(1), 0);
                long n09 = y71.n0(qe4.k(6), 0);
                long n010 = y71.n0(pl.P0(), 1);
                boolean z = e21.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + y71.n0(qe4.k(5), 2) + n06 + n07 + n09 + n010;
                y71.k0 = Long.valueOf(n011);
                y71.j0 = System.currentTimeMillis();
                if (!y71.i0) {
                    pl.e3(new df(qicVar, n011, (byte) 1));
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
