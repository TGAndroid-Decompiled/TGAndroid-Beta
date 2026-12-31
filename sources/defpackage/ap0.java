package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class ap0 implements Runnable {
    public final byte a;
    public final yjf b;

    public ap0(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(null);
                return;
            case 1:
                yjfVar.a(null);
                return;
            case 2:
                pm.h3(new ap0(yjfVar, (byte) 1));
                return;
            case 3:
                h81.l0 = false;
                long u0 = h81.u0(le4.k(4), 5);
                long u02 = h81.u0(le4.k(4), 4);
                long u03 = h81.u0(le4.k(100), 0) + h81.u0(le4.k(0), 0);
                long u04 = h81.u0(le4.k(101), 0) + h81.u0(le4.k(2), 0);
                long u05 = h81.u0(le4.k(5), 1) + h81.u0(le4.k(3), 1);
                long u06 = h81.u0(le4.k(3), 2);
                long u07 = h81.u0(le4.k(4), 3) + h81.u0(new File(le4.k(4), "acache"), 0);
                long u08 = h81.u0(le4.k(1), 0);
                long u09 = h81.u0(le4.k(6), 0);
                long u010 = h81.u0(pm.R0(), 1);
                boolean z = n21.a;
                long u011 = u0 + u02 + u04 + u08 + u03 + u05 + h81.u0(le4.k(5), 2) + u06 + u07 + u09 + u010;
                h81.n0 = Long.valueOf(u011);
                h81.m0 = System.currentTimeMillis();
                if (!h81.l0) {
                    pm.h3(new mg(yjfVar, u011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 5:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 6:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 7:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 8:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 9:
                yjfVar.a(null);
                return;
            case 10:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 11:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                yjfVar.a(Boolean.TRUE);
                return;
            case 13:
                yjfVar.a(1);
                return;
            case 14:
                yjfVar.a(LaunchActivity.T());
                return;
            case 15:
                yjfVar.a("Wallet engine is closed");
                return;
            case 16:
                yjfVar.a(null);
                return;
            default:
                yjfVar.a(null);
                return;
        }
    }
}
