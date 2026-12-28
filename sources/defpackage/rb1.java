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
import org.telegram.ui.Wallet.c;
public final class rb1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public rb1(oy2 oy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = oy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        hi4 hi4Var;
        hi4 hi4Var2;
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
                qy2 qy2Var = ((oy2) this.d).b;
                qy2Var.i0 = false;
                qy2Var.j0 = str2;
                if (str2 == null) {
                    qy2Var.j0 = "";
                }
                qy2Var.k0 = z;
                qy2Var.f(z2, true);
                return;
            case 2:
                h64 h64Var = (h64) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                og4 og4Var = (og4) h64Var.e;
                if (z3) {
                    og4Var.n.remove(str3);
                } else {
                    og4Var.h.remove(str3);
                }
                ne neVar = ((og4) h64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new rt1(neVar, neVar.b, str3, z3, (byte) 6));
                }
                og4 og4Var2 = (og4) h64Var.e;
                if (z4) {
                    int i = og4Var2.s - 1;
                    og4Var2.s = i;
                    if (i < 1 && (hi4Var2 = (hi4) og4Var2.f.poll()) != null) {
                        ((og4) h64Var.e).s++;
                        hi4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = og4Var2.r - 1;
                og4Var2.r = i2;
                if (i2 < 1 && (hi4Var = (hi4) og4Var2.e.poll()) != null) {
                    ((og4) h64Var.e).r++;
                    hi4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                d8f d8fVar = (d8f) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                b2d b2dVar = (b2d) cVar.e;
                db5 db5Var = cVar.c;
                if (db5Var != null && TextUtils.equals(db5Var.c, b2dVar.address) && cVar.c.f(b2dVar.public_key)) {
                    d8fVar.a(null);
                    return;
                } else {
                    cVar.H(z5, z6, false, new p(cVar, d8fVar, b2dVar, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                st7 st7Var = ((gu7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                nm.g(str);
                if (str4.startsWith("@")) {
                    u41.b0(st7Var).i(ki6.M0(2131743114, null)).j();
                    return;
                } else if (z8) {
                    u41.b0(st7Var).i(ki6.M0(2131749004, null)).j();
                    return;
                } else {
                    u41.b0(st7Var).k(false).j();
                    return;
                }
            case 5:
                ny9 ny9Var = (ny9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = ny9Var.w;
                if (!z11 && (nativeInstance = ny9Var.S) == nativeInstance2 && !z9 && !ny9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && ny9Var.b0 == null) {
                            x11 x11Var = new x11(ny9Var.e, ny9Var.f, ny9Var.k(), ny9Var.S, new iy9(ny9Var, nativeInstance));
                            ny9Var.b0 = x11Var;
                            x11Var.b.post(new a6f(x11Var, a.o(), (byte) 6));
                            ny9Var.N();
                            x11 x11Var2 = ny9Var.b0;
                            Handler handler = x11Var2.b;
                            o11 o11Var = x11Var2.d;
                            Objects.requireNonNull(o11Var);
                            handler.post(new x01(o11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    x11 x11Var3 = ny9Var.b0;
                    if (x11Var3 != null) {
                        x11Var3.k();
                        ny9Var.b0 = null;
                    }
                    ny9Var.c0 = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((ck9) ((wlf) this.d).c).r(z12, z13);
                return;
        }
    }

    public rb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public rb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
