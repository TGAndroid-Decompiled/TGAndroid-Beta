package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class un0 implements Runnable {
    public final byte a;
    public final shc b;

    public un0(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(null);
                return;
            case 1:
                shcVar.a(null);
                return;
            case 2:
                gl.d3(new un0(shcVar, (byte) 1));
                return;
            case 3:
                l71.i0 = false;
                long m0 = l71.m0(vd4.k(4), 5);
                long m02 = l71.m0(vd4.k(4), 4);
                long m03 = l71.m0(vd4.k(100), 0) + l71.m0(vd4.k(0), 0);
                long m04 = l71.m0(vd4.k(101), 0) + l71.m0(vd4.k(2), 0);
                long m05 = l71.m0(vd4.k(5), 1) + l71.m0(vd4.k(3), 1);
                long m06 = l71.m0(vd4.k(3), 2);
                long m07 = l71.m0(vd4.k(4), 3) + l71.m0(new File(vd4.k(4), "acache"), 0);
                long m08 = l71.m0(vd4.k(1), 0);
                long m09 = l71.m0(vd4.k(6), 0);
                long m010 = l71.m0(gl.P0(), 1);
                boolean z = r11.a;
                long m011 = m0 + m02 + m04 + m08 + m03 + m05 + l71.m0(vd4.k(5), 2) + m06 + m07 + m09 + m010;
                l71.k0 = Long.valueOf(m011);
                l71.j0 = System.currentTimeMillis();
                if (!l71.i0) {
                    gl.d3(new ue(shcVar, m011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 9:
                shcVar.a(null);
                return;
            case 10:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (shcVar != null) {
                    shcVar.a(null);
                    return;
                }
                return;
            case 12:
                shcVar.a(new l4b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                shcVar.a(Boolean.TRUE);
                return;
            case 14:
                shcVar.a(LaunchActivity.S());
                return;
            case 15:
                shcVar.a("Wallet engine is closed");
                return;
            case 16:
                shcVar.a(null);
                return;
            default:
                shcVar.a(null);
                return;
        }
    }
}
