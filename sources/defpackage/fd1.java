package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class fd1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public fd1(r13 r13Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = r13Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        hm4 hm4Var;
        hm4 hm4Var2;
        String str;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                return;
            case 1:
                String str2 = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                t13 t13Var = ((r13) this.d).b;
                t13Var.i0 = false;
                t13Var.j0 = str2;
                if (str2 == null) {
                    t13Var.j0 = "";
                }
                t13Var.k0 = z;
                t13Var.f(z2, true);
                return;
            case 2:
                lk4 lk4Var = (lk4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                ok4 ok4Var = lk4Var.d;
                if (z3) {
                    ok4Var.n.remove(str3);
                } else {
                    ok4Var.h.remove(str3);
                }
                gz5 gz5Var = lk4Var.d.I;
                if (gz5Var != null) {
                    Utilities.d.b(new mv1(gz5Var, gz5Var.a, str3, z3, (byte) 6));
                }
                ok4 ok4Var2 = lk4Var.d;
                if (z4) {
                    int i = ok4Var2.s - 1;
                    ok4Var2.s = i;
                    if (i < 1 && (hm4Var2 = (hm4) ok4Var2.f.poll()) != null) {
                        lk4Var.d.s++;
                        hm4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = ok4Var2.r - 1;
                ok4Var2.r = i2;
                if (i2 < 1 && (hm4Var = (hm4) ok4Var2.e.poll()) != null) {
                    lk4Var.d.r++;
                    hm4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                kyc kycVar = (kyc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                pf5 pf5Var = cVar.c;
                if (pf5Var != null && TextUtils.equals(pf5Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    kycVar.a(null);
                    return;
                } else {
                    cVar.H(z5, z6, false, new o(cVar, kycVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                c18 c18Var = ((r18) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                cn.g(str);
                if (str4.startsWith("@")) {
                    d61.b0(c18Var).i(xo6.M0(2131743111, null)).j();
                    return;
                } else if (z8) {
                    d61.b0(c18Var).i(xo6.M0(2131749001, null)).j();
                    return;
                } else {
                    d61.b0(c18Var).k(false).j();
                    return;
                }
            case 5:
                e8a e8aVar = (e8a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = e8aVar.w;
                if (!z11 && (nativeInstance = e8aVar.S) == nativeInstance2 && !z9 && !e8aVar.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && e8aVar.b0 == null) {
                            f31 f31Var = new f31(e8aVar.e, e8aVar.f, e8aVar.k(), e8aVar.S, new y7a(e8aVar, nativeInstance));
                            e8aVar.b0 = f31Var;
                            f31Var.b.post(new gwc((byte) 6, f31Var, a.o()));
                            e8aVar.N();
                            f31 f31Var2 = e8aVar.b0;
                            Handler handler = f31Var2.b;
                            w21 w21Var = f31Var2.d;
                            Objects.requireNonNull(w21Var);
                            handler.post(new f21(w21Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    f31 f31Var3 = e8aVar.b0;
                    if (f31Var3 != null) {
                        f31Var3.k();
                        e8aVar.b0 = null;
                    }
                    e8aVar.c0 = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((e6b) ((ccd) this.d).c).g(z12, z13);
                return;
        }
    }

    public fd1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public fd1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
