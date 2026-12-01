package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class un0 implements Runnable {
    public final byte a;
    public final phc b;

    public un0(phc phcVar, byte b) {
        this.a = b;
        this.b = phcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(null);
                return;
            case 1:
                phcVar.a(null);
                return;
            case 2:
                gl.d3(new un0(phcVar, (byte) 1));
                return;
            case 3:
                l71.i0 = false;
                long m0 = l71.m0(ud4.k(4), 5);
                long m02 = l71.m0(ud4.k(4), 4);
                long m03 = l71.m0(ud4.k(100), 0) + l71.m0(ud4.k(0), 0);
                long m04 = l71.m0(ud4.k(101), 0) + l71.m0(ud4.k(2), 0);
                long m05 = l71.m0(ud4.k(5), 1) + l71.m0(ud4.k(3), 1);
                long m06 = l71.m0(ud4.k(3), 2);
                long m07 = l71.m0(ud4.k(4), 3) + l71.m0(new File(ud4.k(4), "acache"), 0);
                long m08 = l71.m0(ud4.k(1), 0);
                long m09 = l71.m0(ud4.k(6), 0);
                long m010 = l71.m0(gl.P0(), 1);
                boolean z = r11.a;
                long m011 = m0 + m02 + m04 + m08 + m03 + m05 + l71.m0(ud4.k(5), 2) + m06 + m07 + m09 + m010;
                l71.k0 = Long.valueOf(m011);
                l71.j0 = System.currentTimeMillis();
                if (!l71.i0) {
                    gl.d3(new ue(phcVar, m011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 9:
                phcVar.a(null);
                return;
            case 10:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (phcVar != null) {
                    phcVar.a(null);
                    return;
                }
                return;
            case 12:
                phcVar.a(new i4b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                phcVar.a(Boolean.TRUE);
                return;
            case 14:
                phcVar.a(LaunchActivity.S());
                return;
            case 15:
                phcVar.a("Wallet engine is closed");
                return;
            case 16:
                phcVar.a(null);
                return;
            default:
                phcVar.a(null);
                return;
        }
    }
}
