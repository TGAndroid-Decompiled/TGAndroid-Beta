package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class eq0 implements Runnable {
    public final byte a;
    public final qhe b;

    public eq0(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(null);
                return;
            case 1:
                qheVar.a(null);
                return;
            case 2:
                an.h3(new eq0(qheVar, (byte) 1));
                return;
            case 3:
                x91.l0 = false;
                long v0 = x91.v0(hk4.k(4), 5);
                long v02 = x91.v0(hk4.k(4), 4);
                long v03 = x91.v0(hk4.k(100), 0) + x91.v0(hk4.k(0), 0);
                long v04 = x91.v0(hk4.k(101), 0) + x91.v0(hk4.k(2), 0);
                long v05 = x91.v0(hk4.k(5), 1) + x91.v0(hk4.k(3), 1);
                long v06 = x91.v0(hk4.k(3), 2);
                long v07 = x91.v0(hk4.k(4), 3) + x91.v0(new File(hk4.k(4), "acache"), 0);
                long v08 = x91.v0(hk4.k(1), 0);
                long v09 = x91.v0(hk4.k(6), 0);
                long v010 = x91.v0(an.R0(), 1);
                boolean z = a41.a;
                long v011 = v0 + v02 + v04 + v08 + v03 + v05 + x91.v0(hk4.k(5), 2) + v06 + v07 + v09 + v010;
                x91.n0 = Long.valueOf(v011);
                x91.m0 = System.currentTimeMillis();
                if (!x91.l0) {
                    an.h3(new qg(qheVar, v011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 5:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 6:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 7:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 8:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 9:
                qheVar.a(null);
                return;
            case 10:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 11:
                if (qheVar != null) {
                    qheVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                qheVar.a(Boolean.TRUE);
                return;
            case 13:
                qheVar.a(1);
                return;
            case 14:
                qheVar.a(LaunchActivity.T());
                return;
            case 15:
                qheVar.a("Wallet engine is closed");
                return;
            case 16:
                qheVar.a(null);
                return;
            default:
                qheVar.a(null);
                return;
        }
    }
}
