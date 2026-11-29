package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class jo0 implements Runnable {
    public final byte a;
    public final rfc b;

    public jo0(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(null);
                return;
            case 1:
                rfcVar.a(null);
                return;
            case 2:
                hm.c3(new jo0(rfcVar, (byte) 1));
                return;
            case 3:
                z71.i0 = false;
                long n0 = z71.n0(ad4.j(4), 5);
                long n02 = z71.n0(ad4.j(4), 4);
                long n03 = z71.n0(ad4.j(100), 0) + z71.n0(ad4.j(0), 0);
                long n04 = z71.n0(ad4.j(101), 0) + z71.n0(ad4.j(2), 0);
                long n05 = z71.n0(ad4.j(5), 1) + z71.n0(ad4.j(3), 1);
                long n06 = z71.n0(ad4.j(3), 2);
                long n07 = z71.n0(ad4.j(4), 3) + z71.n0(new File(ad4.j(4), "acache"), 0);
                long n08 = z71.n0(ad4.j(1), 0);
                long n09 = z71.n0(ad4.j(6), 0);
                long n010 = z71.n0(hm.O0(), 1);
                boolean z = f21.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + z71.n0(ad4.j(5), 2) + n06 + n07 + n09 + n010;
                z71.k0 = Long.valueOf(n011);
                z71.j0 = System.currentTimeMillis();
                if (!z71.i0) {
                    hm.c3(new wf(rfcVar, n011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 9:
                rfcVar.a(null);
                return;
            case 10:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    return;
                }
                return;
            case 12:
                rfcVar.a(new h2b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                rfcVar.a(Boolean.TRUE);
                return;
            case 14:
                rfcVar.a(LaunchActivity.S());
                return;
            case 15:
                rfcVar.a("Wallet engine is closed");
                return;
            case 16:
                rfcVar.a(null);
                return;
            default:
                rfcVar.a(null);
                return;
        }
    }
}
