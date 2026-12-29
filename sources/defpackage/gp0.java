package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class gp0 implements Runnable {
    public final byte a;
    public final ubf b;

    public gp0(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(null);
                return;
            case 1:
                ubfVar.a(null);
                return;
            case 2:
                nm.h3(new gp0(ubfVar, (byte) 1));
                return;
            case 3:
                t81.l0 = false;
                long v0 = t81.v0(pg4.k(4), 5);
                long v02 = t81.v0(pg4.k(4), 4);
                long v03 = t81.v0(pg4.k(100), 0) + t81.v0(pg4.k(0), 0);
                long v04 = t81.v0(pg4.k(101), 0) + t81.v0(pg4.k(2), 0);
                long v05 = t81.v0(pg4.k(5), 1) + t81.v0(pg4.k(3), 1);
                long v06 = t81.v0(pg4.k(3), 2);
                long v07 = t81.v0(pg4.k(4), 3) + t81.v0(new File(pg4.k(4), "acache"), 0);
                long v08 = t81.v0(pg4.k(1), 0);
                long v09 = t81.v0(pg4.k(6), 0);
                long v010 = t81.v0(nm.R0(), 1);
                boolean z = z21.a;
                long v011 = v0 + v02 + v04 + v08 + v03 + v05 + t81.v0(pg4.k(5), 2) + v06 + v07 + v09 + v010;
                t81.n0 = Long.valueOf(v011);
                t81.m0 = System.currentTimeMillis();
                if (!t81.l0) {
                    nm.h3(new lg(ubfVar, v011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 5:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 6:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 7:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 8:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 9:
                ubfVar.a(null);
                return;
            case 10:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 11:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                ubfVar.a(Boolean.TRUE);
                return;
            case 13:
                ubfVar.a(1);
                return;
            case 14:
                ubfVar.a(LaunchActivity.T());
                return;
            case 15:
                ubfVar.a("Wallet engine is closed");
                return;
            case 16:
                ubfVar.a(null);
                return;
            default:
                ubfVar.a(null);
                return;
        }
    }
}
