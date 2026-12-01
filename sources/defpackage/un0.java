package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class un0 implements Runnable {
    public final byte a;
    public final vhc b;

    public un0(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(null);
                return;
            case 1:
                vhcVar.a(null);
                return;
            case 2:
                gl.d3(new un0(vhcVar, (byte) 1));
                return;
            case 3:
                l71.i0 = false;
                long n0 = l71.n0(ud4.k(4), 5);
                long n02 = l71.n0(ud4.k(4), 4);
                long n03 = l71.n0(ud4.k(100), 0) + l71.n0(ud4.k(0), 0);
                long n04 = l71.n0(ud4.k(101), 0) + l71.n0(ud4.k(2), 0);
                long n05 = l71.n0(ud4.k(5), 1) + l71.n0(ud4.k(3), 1);
                long n06 = l71.n0(ud4.k(3), 2);
                long n07 = l71.n0(ud4.k(4), 3) + l71.n0(new File(ud4.k(4), "acache"), 0);
                long n08 = l71.n0(ud4.k(1), 0);
                long n09 = l71.n0(ud4.k(6), 0);
                long n010 = l71.n0(gl.P0(), 1);
                boolean z = r11.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + l71.n0(ud4.k(5), 2) + n06 + n07 + n09 + n010;
                l71.k0 = Long.valueOf(n011);
                l71.j0 = System.currentTimeMillis();
                if (!l71.i0) {
                    gl.d3(new ue(vhcVar, n011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 9:
                vhcVar.a(null);
                return;
            case 10:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    return;
                }
                return;
            case 12:
                vhcVar.a(new m4b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                vhcVar.a(Boolean.TRUE);
                return;
            case 14:
                vhcVar.a(LaunchActivity.S());
                return;
            case 15:
                vhcVar.a("Wallet engine is closed");
                return;
            case 16:
                vhcVar.a(null);
                return;
            default:
                vhcVar.a(null);
                return;
        }
    }
}
