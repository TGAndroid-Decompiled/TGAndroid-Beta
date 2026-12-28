package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class gp0 implements Runnable {
    public final byte a;
    public final d8f b;

    public gp0(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(null);
                return;
            case 1:
                d8fVar.a(null);
                return;
            case 2:
                nm.h3(new gp0(d8fVar, (byte) 1));
                return;
            case 3:
                s81.l0 = false;
                long v0 = s81.v0(og4.k(4), 5);
                long v02 = s81.v0(og4.k(4), 4);
                long v03 = s81.v0(og4.k(100), 0) + s81.v0(og4.k(0), 0);
                long v04 = s81.v0(og4.k(101), 0) + s81.v0(og4.k(2), 0);
                long v05 = s81.v0(og4.k(5), 1) + s81.v0(og4.k(3), 1);
                long v06 = s81.v0(og4.k(3), 2);
                long v07 = s81.v0(og4.k(4), 3) + s81.v0(new File(og4.k(4), "acache"), 0);
                long v08 = s81.v0(og4.k(1), 0);
                long v09 = s81.v0(og4.k(6), 0);
                long v010 = s81.v0(nm.R0(), 1);
                boolean z = y21.a;
                long v011 = v0 + v02 + v04 + v08 + v03 + v05 + s81.v0(og4.k(5), 2) + v06 + v07 + v09 + v010;
                s81.n0 = Long.valueOf(v011);
                s81.m0 = System.currentTimeMillis();
                if (!s81.l0) {
                    nm.h3(new lg(d8fVar, v011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 5:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 6:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 7:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 8:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 9:
                d8fVar.a(null);
                return;
            case 10:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 11:
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                d8fVar.a(Boolean.TRUE);
                return;
            case 13:
                d8fVar.a(1);
                return;
            case 14:
                d8fVar.a(LaunchActivity.T());
                return;
            case 15:
                d8fVar.a("Wallet engine is closed");
                return;
            case 16:
                d8fVar.a(null);
                return;
            default:
                d8fVar.a(null);
                return;
        }
    }
}
