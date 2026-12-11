package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class so0 implements Runnable {
    public final byte a;
    public final xkc b;

    public so0(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(null);
                return;
            case 1:
                xkcVar.a(null);
                return;
            case 2:
                am.f3(new so0(xkcVar, (byte) 1));
                return;
            case 3:
                i81.i0 = false;
                long o0 = i81.o0(gf4.k(4), 5);
                long o02 = i81.o0(gf4.k(4), 4);
                long o03 = i81.o0(gf4.k(100), 0) + i81.o0(gf4.k(0), 0);
                long o04 = i81.o0(gf4.k(101), 0) + i81.o0(gf4.k(2), 0);
                long o05 = i81.o0(gf4.k(5), 1) + i81.o0(gf4.k(3), 1);
                long o06 = i81.o0(gf4.k(3), 2);
                long o07 = i81.o0(gf4.k(4), 3) + i81.o0(new File(gf4.k(4), "acache"), 0);
                long o08 = i81.o0(gf4.k(1), 0);
                long o09 = i81.o0(gf4.k(6), 0);
                long o010 = i81.o0(am.Q0(), 1);
                boolean z = o21.a;
                long o011 = o0 + o02 + o04 + o08 + o03 + o05 + i81.o0(gf4.k(5), 2) + o06 + o07 + o09 + o010;
                i81.k0 = Long.valueOf(o011);
                i81.j0 = System.currentTimeMillis();
                if (!i81.i0) {
                    am.f3(new pf(xkcVar, o011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 9:
                xkcVar.a(null);
                return;
            case 10:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                xkcVar.a(Boolean.TRUE);
                return;
            case 13:
                xkcVar.a(LaunchActivity.S());
                return;
            case 14:
                xkcVar.a("Wallet engine is closed");
                return;
            case 15:
                xkcVar.a(null);
                return;
            default:
                xkcVar.a(null);
                return;
        }
    }
}
