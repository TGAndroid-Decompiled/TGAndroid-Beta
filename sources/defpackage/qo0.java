package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class qo0 implements Runnable {
    public final byte a;
    public final cqc b;

    public qo0(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(null);
                return;
            case 1:
                cqcVar.a(null);
                return;
            case 2:
                bm.g3(new qo0(cqcVar, (byte) 1));
                return;
            case 3:
                i81.i0 = false;
                long n0 = i81.n0(uf4.k(4), 5);
                long n02 = i81.n0(uf4.k(4), 4);
                long n03 = i81.n0(uf4.k(100), 0) + i81.n0(uf4.k(0), 0);
                long n04 = i81.n0(uf4.k(101), 0) + i81.n0(uf4.k(2), 0);
                long n05 = i81.n0(uf4.k(5), 1) + i81.n0(uf4.k(3), 1);
                long n06 = i81.n0(uf4.k(3), 2);
                long n07 = i81.n0(uf4.k(4), 3) + i81.n0(new File(uf4.k(4), "acache"), 0);
                long n08 = i81.n0(uf4.k(1), 0);
                long n09 = i81.n0(uf4.k(6), 0);
                long n010 = i81.n0(bm.R0(), 1);
                boolean z = l21.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + i81.n0(uf4.k(5), 2) + n06 + n07 + n09 + n010;
                i81.k0 = Long.valueOf(n011);
                i81.j0 = System.currentTimeMillis();
                if (!i81.i0) {
                    bm.g3(new qf(cqcVar, n011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 9:
                cqcVar.a(null);
                return;
            case 10:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                cqcVar.a(Boolean.TRUE);
                return;
            case 13:
                cqcVar.a(1);
                return;
            case 14:
                cqcVar.a(LaunchActivity.T());
                return;
            case 15:
                cqcVar.a("Wallet engine is closed");
                return;
            case 16:
                cqcVar.a(null);
                return;
            default:
                cqcVar.a(null);
                return;
        }
    }
}
