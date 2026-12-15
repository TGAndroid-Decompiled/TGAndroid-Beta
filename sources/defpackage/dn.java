package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class dn implements Runnable {
    public final byte a;
    public final fn b;

    public dn(fn fnVar, byte b) {
        this.a = b;
        this.b = fnVar;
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
                fn fnVar = this.b;
                if (fnVar.E0 != null) {
                    ol0.d();
                    fnVar.E0 = null;
                }
                fnVar.D0 = false;
                fnVar.k();
                fnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                fn fnVar2 = this.b;
                fnVar2.k();
                fnVar2.e = null;
                if (fnVar2.N >= 0 && fnVar2.M == -1) {
                    fnVar2.N = -1L;
                }
                fnVar2.x(false);
                fnVar2.t();
                return;
            case 5:
                fn fnVar3 = this.b;
                if (!fnVar3.d0 && !fnVar3.x && !fnVar3.D0 && fnVar3.E0 == null) {
                    fnVar3.h0 = (float) System.currentTimeMillis();
                    if (gb9.U0 == null) {
                        gb9.k();
                    }
                    fnVar3.D0 = true;
                    fnVar3.e = null;
                    ol0.A++;
                    ur3 ur3Var = gb9.U0;
                    dn dnVar = new dn(fnVar3, (byte) 9);
                    fnVar3.E0 = dnVar;
                    ur3Var.postRunnable(dnVar);
                    return;
                }
                return;
            case 6:
                fn fnVar4 = this.b;
                fnVar4.k();
                if (fnVar4.v0 != null && fnVar4.O) {
                    xf4.H(fnVar4.K).b0(fnVar4.v0.c, false, false);
                }
                int i2 = fnVar4.P;
                if (i2 <= 0) {
                    fnVar4.O = true;
                } else {
                    fnVar4.P = i2 - 1;
                }
                if (!fnVar4.G) {
                    fnVar4.F = true;
                } else {
                    fnVar4.G = false;
                }
                fnVar4.e = null;
                if (fnVar4.N >= 0) {
                    fnVar4.r = fnVar4.w;
                    fnVar4.s = null;
                } else if (!fnVar4.b) {
                    fnVar4.r = fnVar4.w;
                } else if (fnVar4.r == null) {
                    cn cnVar = fnVar4.s;
                    if (cnVar == null) {
                        fnVar4.r = fnVar4.w;
                    } else {
                        fnVar4.r = cnVar;
                        fnVar4.s = fnVar4.w;
                    }
                } else {
                    fnVar4.s = fnVar4.w;
                }
                fnVar4.w = null;
                if (fnVar4.Q) {
                    fnVar4.Q = false;
                    fnVar4.z0++;
                    fnVar4.j();
                }
                if (fnVar4.d[3] < fnVar4.c) {
                    float f = fnVar4.h0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    fnVar4.c = i;
                }
                if (fnVar4.N >= 0 && fnVar4.M == -1) {
                    fnVar4.N = -1L;
                }
                fnVar4.c = fnVar4.d[3];
                Iterator it = fnVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!fnVar4.c0 && fnVar4.E) || (fnVar4.n == null && fnVar4.r != null)) {
                    fnVar4.t();
                }
                fnVar4.x(false);
                return;
            case 7:
                fn fnVar5 = this.b;
                if (fnVar5.d0) {
                    bm.f3(fnVar5.G0);
                    return;
                }
                if (!fnVar5.y && fnVar5.e0 == null) {
                    fnVar5.e0 = AnimatedFileNative.a(fnVar5.H.getAbsolutePath(), fnVar5.d, fnVar5.K, fnVar5.I, fnVar5.v0, false);
                    if (fnVar5.e0 == null && (!fnVar5.o0 || fnVar5.H0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fnVar5.f0 = z3;
                    if (fnVar5.e0 != null) {
                        int[] iArr = fnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            fnVar5.e0.f();
                            fnVar5.e0 = null;
                        }
                    }
                    fnVar5.d();
                    fnVar5.E();
                    if (fnVar5.o0 && fnVar5.e0 == null) {
                        int i3 = fnVar5.H0;
                        fnVar5.H0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            fnVar5.y = z4;
                            bm.f3(new dn(fnVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    fnVar5.y = z4;
                    bm.f3(new dn(fnVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                if (fnVar5.A0 != null) {
                    if (fnVar5.w == null) {
                        if (!fnVar5.h.isEmpty()) {
                            fnVar5.w = (cn) fnVar5.h.remove(0);
                        } else {
                            fnVar5.w = new cn(Bitmap.createBitmap(fnVar5.k0, fnVar5.j0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (fnVar5.B0 == null) {
                        fnVar5.B0 = new Object();
                    }
                    System.currentTimeMillis();
                    p40 p40Var = fnVar5.B0;
                    int i4 = p40Var.a;
                    ol0 ol0Var = fnVar5.A0;
                    int g = ol0Var.g(ol0Var.i, fnVar5.w.b);
                    p40Var.a = ol0Var.i;
                    if (ol0Var.q && !ol0Var.e.isEmpty()) {
                        int i5 = ol0Var.i + 1;
                        ol0Var.i = i5;
                        if (i5 >= ol0Var.e.size()) {
                            ol0Var.i = 0;
                        }
                    }
                    if (g != -1 && fnVar5.B0.a < i4) {
                        fnVar5.Q = true;
                    }
                    int[] iArr2 = fnVar5.d;
                    cn cnVar2 = fnVar5.w;
                    int max = fnVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, fnVar5.A0.e.size()));
                    cnVar2.e = max;
                    iArr2[3] = max;
                    fnVar5.w.f = false;
                    if (fnVar5.A0.h()) {
                        bm.f3(fnVar5.F0);
                    }
                    if (g == -1) {
                        bm.f3(fnVar5.C0);
                        return;
                    } else {
                        bm.f3(fnVar5.G0);
                        return;
                    }
                }
                if (fnVar5.e0 == null) {
                    int[] iArr3 = fnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        bm.f3(fnVar5.C0);
                        return;
                    }
                }
                if (fnVar5.w == null) {
                    int[] iArr4 = fnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!fnVar5.h.isEmpty()) {
                            fnVar5.w = (cn) fnVar5.h.remove(0);
                        } else {
                            int[] iArr5 = fnVar5.d;
                            float f2 = fnVar5.n0;
                            fnVar5.w = new cn(Bitmap.createBitmap((int) (iArr5[0] * f2), (int) (iArr5[1] * f2), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (fnVar5.M >= 0) {
                    fnVar5.d[3] = (int) fnVar5.M;
                    long j = fnVar5.M;
                    synchronized (fnVar5.R) {
                        fnVar5.M = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = fnVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    fnVar5.e0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (fnVar5.w != null) {
                    System.currentTimeMillis();
                    if (fnVar5.e0.c(fnVar5.w.b, false, fnVar5.h0, fnVar5.i0, fnVar5.l0) == 0) {
                        bm.f3(fnVar5.C0);
                        return;
                    }
                    if (!fnVar5.f) {
                        if (fnVar5.e0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fnVar5.f = z2;
                    }
                    int i6 = fnVar5.d[3];
                    if (i6 < fnVar5.c) {
                        fnVar5.Q = true;
                    }
                    if (z) {
                        fnVar5.c = i6;
                    }
                    cn cnVar3 = fnVar5.w;
                    cnVar3.e = i6;
                    if (fnVar5.e0.a[6] == 1) {
                        z5 = true;
                    }
                    cnVar3.f = z5;
                }
                bm.f3(fnVar5.G0);
                return;
            case 8:
                fn fnVar6 = this.b;
                th9 th9Var = fnVar6.t0;
                Iterator it2 = th9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = fnVar6.s0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((th9Var.isEmpty() || fnVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                fn fnVar7 = this.b;
                try {
                    fnVar7.A0.c();
                } catch (Throwable th2) {
                    cg4.g(th2, true);
                }
                bm.f3(new dn(fnVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
