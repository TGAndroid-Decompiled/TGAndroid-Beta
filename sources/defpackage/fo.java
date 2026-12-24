package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class fo implements Runnable {
    public final byte a;
    public final ho b;

    public fo(ho hoVar, byte b) {
        this.a = b;
        this.b = hoVar;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        View view = null;
        switch (this.a) {
            case 0:
                this.b.i();
                return;
            case 1:
                ho hoVar = this.b;
                if (hoVar.F0 != null) {
                    fn0.d();
                    hoVar.F0 = null;
                }
                hoVar.E0 = false;
                hoVar.k();
                hoVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                ho hoVar2 = this.b;
                hoVar2.k();
                hoVar2.e = null;
                if (hoVar2.Q >= 0 && hoVar2.P == -1) {
                    hoVar2.Q = -1L;
                }
                hoVar2.x(false);
                hoVar2.t();
                return;
            case 5:
                ho hoVar3 = this.b;
                if (!hoVar3.g0 && !hoVar3.x && !hoVar3.E0 && hoVar3.F0 == null) {
                    hoVar3.k0 = (float) System.currentTimeMillis();
                    if (vj9.V0 == null) {
                        vj9.k();
                    }
                    hoVar3.E0 = true;
                    hoVar3.e = null;
                    fn0.A++;
                    qv3 qv3Var = vj9.V0;
                    fo foVar = new fo(hoVar3, (byte) 9);
                    hoVar3.F0 = foVar;
                    qv3Var.postRunnable(foVar);
                    return;
                }
                return;
            case 6:
                ho hoVar4 = this.b;
                hoVar4.k();
                if (hoVar4.w0 != null && hoVar4.R) {
                    ok4.I(hoVar4.N).c0(hoVar4.w0.c, false, false);
                }
                int i2 = hoVar4.S;
                if (i2 <= 0) {
                    hoVar4.R = true;
                } else {
                    hoVar4.S = i2 - 1;
                }
                if (!hoVar4.J) {
                    hoVar4.I = true;
                } else {
                    hoVar4.J = false;
                }
                hoVar4.e = null;
                if (hoVar4.Q >= 0) {
                    hoVar4.r = hoVar4.w;
                    hoVar4.s = null;
                } else if (!hoVar4.b) {
                    hoVar4.r = hoVar4.w;
                } else if (hoVar4.r == null) {
                    eo eoVar = hoVar4.s;
                    if (eoVar == null) {
                        hoVar4.r = hoVar4.w;
                    } else {
                        hoVar4.r = eoVar;
                        hoVar4.s = hoVar4.w;
                    }
                } else {
                    hoVar4.s = hoVar4.w;
                }
                hoVar4.w = null;
                if (hoVar4.T) {
                    hoVar4.T = false;
                    hoVar4.A0++;
                    hoVar4.j();
                }
                if (hoVar4.d[3] < hoVar4.c) {
                    float f = hoVar4.k0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    hoVar4.c = i;
                }
                if (hoVar4.Q >= 0 && hoVar4.P == -1) {
                    hoVar4.Q = -1L;
                }
                hoVar4.c = hoVar4.d[3];
                Iterator it = hoVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!hoVar4.f0 && hoVar4.H) || (hoVar4.n == null && hoVar4.r != null)) {
                    hoVar4.t();
                }
                hoVar4.x(false);
                return;
            case 7:
                ho hoVar5 = this.b;
                if (hoVar5.g0) {
                    cn.g3(hoVar5.H0);
                    return;
                }
                if (!hoVar5.y && hoVar5.h0 == null) {
                    hoVar5.h0 = AnimatedFileNative.a(hoVar5.K.getAbsolutePath(), hoVar5.d, hoVar5.N, hoVar5.L, hoVar5.w0, false);
                    if (hoVar5.h0 == null && (!hoVar5.r0 || hoVar5.I0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hoVar5.i0 = z3;
                    if (hoVar5.h0 != null) {
                        int[] iArr = hoVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            hoVar5.h0.f();
                            hoVar5.h0 = null;
                        }
                    }
                    hoVar5.d();
                    hoVar5.E();
                    if (hoVar5.r0 && hoVar5.h0 == null) {
                        int i3 = hoVar5.I0;
                        hoVar5.I0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            hoVar5.y = z4;
                            cn.g3(new fo(hoVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    hoVar5.y = z4;
                    cn.g3(new fo(hoVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                if (hoVar5.B0 != null) {
                    if (hoVar5.w == null) {
                        if (!hoVar5.h.isEmpty()) {
                            hoVar5.w = (eo) hoVar5.h.remove(0);
                        } else {
                            hoVar5.w = new eo(Bitmap.createBitmap(hoVar5.n0, hoVar5.m0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (hoVar5.C0 == null) {
                        hoVar5.C0 = new Object();
                    }
                    System.currentTimeMillis();
                    z50 z50Var = hoVar5.C0;
                    int i4 = z50Var.a;
                    fn0 fn0Var = hoVar5.B0;
                    int g = fn0Var.g(fn0Var.i, hoVar5.w.b);
                    z50Var.a = fn0Var.i;
                    if (fn0Var.q && !fn0Var.e.isEmpty()) {
                        int i5 = fn0Var.i + 1;
                        fn0Var.i = i5;
                        if (i5 >= fn0Var.e.size()) {
                            fn0Var.i = 0;
                        }
                    }
                    if (g != -1 && hoVar5.C0.a < i4) {
                        hoVar5.T = true;
                    }
                    int[] iArr2 = hoVar5.d;
                    eo eoVar2 = hoVar5.w;
                    int max = hoVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, hoVar5.B0.e.size()));
                    eoVar2.e = max;
                    iArr2[3] = max;
                    hoVar5.w.f = false;
                    if (hoVar5.B0.h()) {
                        cn.g3(hoVar5.G0);
                    }
                    if (g == -1) {
                        cn.g3(hoVar5.D0);
                        return;
                    } else {
                        cn.g3(hoVar5.H0);
                        return;
                    }
                }
                if (hoVar5.h0 == null) {
                    int[] iArr3 = hoVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        cn.g3(hoVar5.D0);
                        return;
                    }
                }
                if (hoVar5.w == null) {
                    int[] iArr4 = hoVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!hoVar5.h.isEmpty()) {
                            hoVar5.w = (eo) hoVar5.h.remove(0);
                        } else {
                            int[] iArr5 = hoVar5.d;
                            float f2 = hoVar5.q0;
                            hoVar5.w = new eo(Bitmap.createBitmap((int) (iArr5[0] * f2), (int) (iArr5[1] * f2), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (hoVar5.P >= 0) {
                    hoVar5.d[3] = (int) hoVar5.P;
                    long j = hoVar5.P;
                    synchronized (hoVar5.U) {
                        hoVar5.P = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = hoVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    hoVar5.h0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (hoVar5.w != null) {
                    System.currentTimeMillis();
                    if (hoVar5.h0.c(hoVar5.w.b, false, hoVar5.k0, hoVar5.l0, hoVar5.o0) == 0) {
                        cn.g3(hoVar5.D0);
                        return;
                    }
                    if (!hoVar5.f) {
                        if (hoVar5.h0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        hoVar5.f = z2;
                    }
                    int i6 = hoVar5.d[3];
                    if (i6 < hoVar5.c) {
                        hoVar5.T = true;
                    }
                    if (z) {
                        hoVar5.c = i6;
                    }
                    eo eoVar3 = hoVar5.w;
                    eoVar3.e = i6;
                    if (hoVar5.h0.a[6] == 1) {
                        z5 = true;
                    }
                    eoVar3.f = z5;
                }
                cn.g3(hoVar5.H0);
                return;
            case 8:
                ho hoVar6 = this.b;
                hq9 hq9Var = hoVar6.u0;
                Iterator it2 = hq9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = hoVar6.t0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((hq9Var.isEmpty() || hoVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                ho hoVar7 = this.b;
                try {
                    hoVar7.B0.c();
                } catch (Throwable th2) {
                    tk4.g(th2, true);
                }
                cn.g3(new fo(hoVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
