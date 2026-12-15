package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class so0 implements Runnable {
    public final byte a;
    public final qmc b;

    public so0(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(null);
                return;
            case 1:
                qmcVar.a(null);
                return;
            case 2:
                bm.f3(new so0(qmcVar, (byte) 1));
                return;
            case 3:
                l81.i0 = false;
                long o0 = l81.o0(uf4.k(4), 5);
                long o02 = l81.o0(uf4.k(4), 4);
                long o03 = l81.o0(uf4.k(100), 0) + l81.o0(uf4.k(0), 0);
                long o04 = l81.o0(uf4.k(101), 0) + l81.o0(uf4.k(2), 0);
                long o05 = l81.o0(uf4.k(5), 1) + l81.o0(uf4.k(3), 1);
                long o06 = l81.o0(uf4.k(3), 2);
                long o07 = l81.o0(uf4.k(4), 3) + l81.o0(new File(uf4.k(4), "acache"), 0);
                long o08 = l81.o0(uf4.k(1), 0);
                long o09 = l81.o0(uf4.k(6), 0);
                long o010 = l81.o0(bm.Q0(), 1);
                boolean z = o21.a;
                long o011 = o0 + o02 + o04 + o08 + o03 + o05 + l81.o0(uf4.k(5), 2) + o06 + o07 + o09 + o010;
                l81.k0 = Long.valueOf(o011);
                l81.j0 = System.currentTimeMillis();
                if (!l81.i0) {
                    bm.f3(new qf(qmcVar, o011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 9:
                qmcVar.a(null);
                return;
            case 10:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (qmcVar != null) {
                    qmcVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                qmcVar.a(Boolean.TRUE);
                return;
            case 13:
                qmcVar.a(LaunchActivity.S());
                return;
            case 14:
                qmcVar.a("Wallet engine is closed");
                return;
            case 15:
                qmcVar.a(null);
                return;
            default:
                qmcVar.a(null);
                return;
        }
    }
}
