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
public final class dd1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public dd1(p13 p13Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = p13Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        fm4 fm4Var;
        fm4 fm4Var2;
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
                r13 r13Var = ((p13) this.d).b;
                r13Var.i0 = false;
                r13Var.j0 = str2;
                if (str2 == null) {
                    r13Var.j0 = "";
                }
                r13Var.k0 = z;
                r13Var.f(z2, true);
                return;
            case 2:
                jk4 jk4Var = (jk4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                mk4 mk4Var = jk4Var.d;
                if (z3) {
                    mk4Var.n.remove(str3);
                } else {
                    mk4Var.h.remove(str3);
                }
                cz5 cz5Var = jk4Var.d.I;
                if (cz5Var != null) {
                    Utilities.d.b(new kv1(cz5Var, cz5Var.a, str3, z3, (byte) 6));
                }
                mk4 mk4Var2 = jk4Var.d;
                if (z4) {
                    int i = mk4Var2.s - 1;
                    mk4Var2.s = i;
                    if (i < 1 && (fm4Var2 = (fm4) mk4Var2.f.poll()) != null) {
                        jk4Var.d.s++;
                        fm4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = mk4Var2.r - 1;
                mk4Var2.r = i2;
                if (i2 < 1 && (fm4Var = (fm4) mk4Var2.e.poll()) != null) {
                    jk4Var.d.r++;
                    fm4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                cxc cxcVar = (cxc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                lf5 lf5Var = cVar.c;
                if (lf5Var != null && TextUtils.equals(lf5Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    cxcVar.a(null);
                    return;
                } else {
                    cVar.H(z5, z6, false, new o(cVar, cxcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                o08 o08Var = ((d18) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                cn.g(str);
                if (str4.startsWith("@")) {
                    b61.b0(o08Var).i(uo6.M0(2131743114, null)).j();
                    return;
                } else if (z8) {
                    b61.b0(o08Var).i(uo6.M0(2131749004, null)).j();
                    return;
                } else {
                    b61.b0(o08Var).k(false).j();
                    return;
                }
            case 5:
                e7a e7aVar = (e7a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = e7aVar.w;
                if (!z11 && (nativeInstance = e7aVar.S) == nativeInstance2 && !z9 && !e7aVar.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && e7aVar.b0 == null) {
                            d31 d31Var = new d31(e7aVar.e, e7aVar.f, e7aVar.k(), e7aVar.S, new y6a(e7aVar, nativeInstance));
                            e7aVar.b0 = d31Var;
                            d31Var.b.post(new xuc((byte) 6, d31Var, a.o()));
                            e7aVar.N();
                            d31 d31Var2 = e7aVar.b0;
                            Handler handler = d31Var2.b;
                            u21 u21Var = d31Var2.d;
                            Objects.requireNonNull(u21Var);
                            handler.post(new d21(u21Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    d31 d31Var3 = e7aVar.b0;
                    if (d31Var3 != null) {
                        d31Var3.k();
                        e7aVar.b0 = null;
                    }
                    e7aVar.c0 = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((f5b) ((sad) this.d).c).g(z12, z13);
                return;
        }
    }

    public dd1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public dd1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
