package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class iq0 implements Runnable {
    public final byte a;
    public final kyc b;

    public iq0(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(null);
                return;
            case 1:
                kycVar.a(null);
                return;
            case 2:
                cn.g3(new iq0(kycVar, (byte) 1));
                return;
            case 3:
                da1.l0 = false;
                long u0 = da1.u0(ok4.k(4), 5);
                long u02 = da1.u0(ok4.k(4), 4);
                long u03 = da1.u0(ok4.k(100), 0) + da1.u0(ok4.k(0), 0);
                long u04 = da1.u0(ok4.k(101), 0) + da1.u0(ok4.k(2), 0);
                long u05 = da1.u0(ok4.k(5), 1) + da1.u0(ok4.k(3), 1);
                long u06 = da1.u0(ok4.k(3), 2);
                long u07 = da1.u0(ok4.k(4), 3) + da1.u0(new File(ok4.k(4), "acache"), 0);
                long u08 = da1.u0(ok4.k(1), 0);
                long u09 = da1.u0(ok4.k(6), 0);
                long u010 = da1.u0(cn.R0(), 1);
                boolean z = g41.a;
                long u011 = u0 + u02 + u04 + u08 + u03 + u05 + da1.u0(ok4.k(5), 2) + u06 + u07 + u09 + u010;
                da1.n0 = Long.valueOf(u011);
                da1.m0 = System.currentTimeMillis();
                if (!da1.l0) {
                    cn.g3(new rg(kycVar, u011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 5:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 6:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 7:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 8:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 9:
                kycVar.a(null);
                return;
            case 10:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 11:
                if (kycVar != null) {
                    kycVar.a(null);
                    return;
                }
                return;
            case 12:
                int i = ShortcutResultReceiver.a;
                kycVar.a(Boolean.TRUE);
                return;
            case 13:
                kycVar.a(1);
                return;
            case 14:
                kycVar.a(LaunchActivity.T());
                return;
            case 15:
                kycVar.a("Wallet engine is closed");
                return;
            case 16:
                kycVar.a(null);
                return;
            default:
                kycVar.a(null);
                return;
        }
    }
}
