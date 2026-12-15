package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class so0 implements Runnable {
    public final byte a;
    public final cnc b;

    public so0(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(null);
                return;
            case 1:
                cncVar.a(null);
                return;
            case 2:
                bm.f3(new so0(cncVar, (byte) 1));
                return;
            case 3:
                l81.i0 = false;
                long o0 = l81.o0(xf4.k(4), 5);
                long o02 = l81.o0(xf4.k(4), 4);
                long o03 = l81.o0(xf4.k(100), 0) + l81.o0(xf4.k(0), 0);
                long o04 = l81.o0(xf4.k(101), 0) + l81.o0(xf4.k(2), 0);
                long o05 = l81.o0(xf4.k(5), 1) + l81.o0(xf4.k(3), 1);
                long o06 = l81.o0(xf4.k(3), 2);
                long o07 = l81.o0(xf4.k(4), 3) + l81.o0(new File(xf4.k(4), "acache"), 0);
                long o08 = l81.o0(xf4.k(1), 0);
                long o09 = l81.o0(xf4.k(6), 0);
                long o010 = l81.o0(bm.Q0(), 1);
                boolean z = o21.a;
                long o011 = o0 + o02 + o04 + o08 + o03 + o05 + l81.o0(xf4.k(5), 2) + o06 + o07 + o09 + o010;
                l81.k0 = Long.valueOf(o011);
                l81.j0 = System.currentTimeMillis();
                if (!l81.i0) {
                    bm.f3(new qf(cncVar, o011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 5:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 6:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 7:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 8:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 9:
                cncVar.a(null);
                return;
            case 10:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 11:
                if (cncVar != null) {
                    cncVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                cncVar.a(Boolean.TRUE);
                return;
            case 13:
                cncVar.a(LaunchActivity.S());
                return;
            case 14:
                cncVar.a("Wallet engine is closed");
                return;
            case 15:
                cncVar.a(null);
                return;
            default:
                cncVar.a(null);
                return;
        }
    }
}
