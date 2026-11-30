package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class jn0 implements Runnable {
    public final byte a;
    public final gfc b;

    public jn0(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(null);
                return;
            case 1:
                gfcVar.a(null);
                return;
            case 2:
                gl.d3(new jn0(gfcVar, (byte) 1));
                return;
            case 3:
                a71.i0 = false;
                long l0 = a71.l0(tc4.k(4), 5);
                long l02 = a71.l0(tc4.k(4), 4);
                long l03 = a71.l0(tc4.k(100), 0) + a71.l0(tc4.k(0), 0);
                long l04 = a71.l0(tc4.k(101), 0) + a71.l0(tc4.k(2), 0);
                long l05 = a71.l0(tc4.k(5), 1) + a71.l0(tc4.k(3), 1);
                long l06 = a71.l0(tc4.k(3), 2);
                long l07 = a71.l0(tc4.k(4), 3) + a71.l0(new File(tc4.k(4), "acache"), 0);
                long l08 = a71.l0(tc4.k(1), 0);
                long l09 = a71.l0(tc4.k(6), 0);
                long l010 = a71.l0(gl.P0(), 1);
                boolean z = g11.a;
                long l011 = l0 + l02 + l04 + l08 + l03 + l05 + a71.l0(tc4.k(5), 2) + l06 + l07 + l09 + l010;
                a71.k0 = Long.valueOf(l011);
                a71.j0 = System.currentTimeMillis();
                if (!a71.i0) {
                    gl.d3(new ue(gfcVar, l011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 9:
                gfcVar.a(null);
                return;
            case 10:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    return;
                }
                return;
            case 12:
                gfcVar.a(new b2b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                gfcVar.a(Boolean.TRUE);
                return;
            case 14:
                gfcVar.a(LaunchActivity.S());
                return;
            case 15:
                gfcVar.a("Wallet engine is closed");
                return;
            case 16:
                gfcVar.a(null);
                return;
            default:
                gfcVar.a(null);
                return;
        }
    }
}
