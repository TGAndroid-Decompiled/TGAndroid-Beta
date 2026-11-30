package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class jn0 implements Runnable {
    public final byte a;
    public final ngc b;

    public jn0(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(null);
                return;
            case 1:
                ngcVar.a(null);
                return;
            case 2:
                hl.d3(new jn0(ngcVar, (byte) 1));
                return;
            case 3:
                a71.i0 = false;
                long m0 = a71.m0(zc4.k(4), 5);
                long m02 = a71.m0(zc4.k(4), 4);
                long m03 = a71.m0(zc4.k(100), 0) + a71.m0(zc4.k(0), 0);
                long m04 = a71.m0(zc4.k(101), 0) + a71.m0(zc4.k(2), 0);
                long m05 = a71.m0(zc4.k(5), 1) + a71.m0(zc4.k(3), 1);
                long m06 = a71.m0(zc4.k(3), 2);
                long m07 = a71.m0(zc4.k(4), 3) + a71.m0(new File(zc4.k(4), "acache"), 0);
                long m08 = a71.m0(zc4.k(1), 0);
                long m09 = a71.m0(zc4.k(6), 0);
                long m010 = a71.m0(hl.P0(), 1);
                boolean z = g11.a;
                long m011 = m0 + m02 + m04 + m08 + m03 + m05 + a71.m0(zc4.k(5), 2) + m06 + m07 + m09 + m010;
                a71.k0 = Long.valueOf(m011);
                a71.j0 = System.currentTimeMillis();
                if (!a71.i0) {
                    hl.d3(new ve(ngcVar, m011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 9:
                ngcVar.a(null);
                return;
            case 10:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    return;
                }
                return;
            case 12:
                ngcVar.a(new h3b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                ngcVar.a(Boolean.TRUE);
                return;
            case 14:
                ngcVar.a(LaunchActivity.S());
                return;
            case 15:
                ngcVar.a("Wallet engine is closed");
                return;
            case 16:
                ngcVar.a(null);
                return;
            default:
                ngcVar.a(null);
                return;
        }
    }
}
