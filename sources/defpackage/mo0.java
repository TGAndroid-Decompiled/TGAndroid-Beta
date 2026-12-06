package defpackage;

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;
public final class mo0 implements Runnable {
    public final byte a;
    public final mkc b;

    public mo0(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(null);
                return;
            case 1:
                mkcVar.a(null);
                return;
            case 2:
                ul.e3(new mo0(mkcVar, (byte) 1));
                return;
            case 3:
                d81.i0 = false;
                long n0 = d81.n0(df4.k(4), 5);
                long n02 = d81.n0(df4.k(4), 4);
                long n03 = d81.n0(df4.k(100), 0) + d81.n0(df4.k(0), 0);
                long n04 = d81.n0(df4.k(101), 0) + d81.n0(df4.k(2), 0);
                long n05 = d81.n0(df4.k(5), 1) + d81.n0(df4.k(3), 1);
                long n06 = d81.n0(df4.k(3), 2);
                long n07 = d81.n0(df4.k(4), 3) + d81.n0(new File(df4.k(4), "acache"), 0);
                long n08 = d81.n0(df4.k(1), 0);
                long n09 = d81.n0(df4.k(6), 0);
                long n010 = d81.n0(ul.P0(), 1);
                boolean z = j21.a;
                long n011 = n0 + n02 + n04 + n08 + n03 + n05 + d81.n0(df4.k(5), 2) + n06 + n07 + n09 + n010;
                d81.k0 = Long.valueOf(n011);
                d81.j0 = System.currentTimeMillis();
                if (!d81.i0) {
                    ul.e3(new kf(mkcVar, n011, (byte) 1));
                    return;
                }
                return;
            case 4:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 5:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 6:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 7:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 8:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 9:
                mkcVar.a(null);
                return;
            case 10:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 11:
                if (mkcVar != null) {
                    mkcVar.a(null);
                    return;
                }
                return;
            case 12:
                mkcVar.a(new c7b());
                return;
            case 13:
                int i = ShortcutResultReceiver.a;
                mkcVar.a(Boolean.TRUE);
                return;
            case 14:
                mkcVar.a(LaunchActivity.S());
                return;
            case 15:
                mkcVar.a("Wallet engine is closed");
                return;
            case 16:
                mkcVar.a(null);
                return;
            default:
                mkcVar.a(null);
                return;
        }
    }
}
