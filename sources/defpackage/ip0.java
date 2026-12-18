package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class ip0 implements Runnable {
    public final byte a;
    public final yvc b;

    public ip0(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(null);
                return;
            case 1:
                yvcVar.a(null);
                return;
            case 2:
                cm.f3(new ip0(yvcVar, (byte) 1));
                return;
            case 3:
                c91.l0 = false;
                long u0 = c91.u0(kj4.k(4), 5);
                long u02 = c91.u0(kj4.k(4), 4);
                long u03 = c91.u0(kj4.k(100), 0) + c91.u0(kj4.k(0), 0);
                long u04 = c91.u0(kj4.k(101), 0) + c91.u0(kj4.k(2), 0);
                long u05 = c91.u0(kj4.k(5), 1) + c91.u0(kj4.k(3), 1);
                long u06 = c91.u0(kj4.k(3), 2);
                long u07 = c91.u0(kj4.k(4), 3) + c91.u0(new File(kj4.k(4), "acache"), 0);
                long u08 = c91.u0(kj4.k(1), 0);
                long u09 = c91.u0(kj4.k(6), 0);
                long u010 = c91.u0(cm.Q0(), 1);
                boolean z = g31.a;
                long u011 = u0 + u02 + u04 + u08 + u03 + u05 + c91.u0(kj4.k(5), 2) + u06 + u07 + u09 + u010;
                c91.n0 = Long.valueOf(u011);
                c91.m0 = System.currentTimeMillis();
                if (!c91.l0) {
                    cm.f3(new rf(yvcVar, u011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 9:
                yvcVar.a(null);
                return;
            case 10:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                yvcVar.a(Boolean.TRUE);
                return;
            case 13:
                yvcVar.a(LaunchActivity.S());
                return;
            case 14:
                yvcVar.a("Wallet engine is closed");
                return;
            case 15:
                yvcVar.a(null);
                return;
            default:
                yvcVar.a(null);
                return;
        }
    }
}
