package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class cn implements Runnable {
    public final byte a;
    public final en b;

    public cn(en enVar, byte b) {
        this.a = b;
        this.b = enVar;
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
                en enVar = this.b;
                if (enVar.E0 != null) {
                    ol0.d();
                    enVar.E0 = null;
                }
                enVar.D0 = false;
                enVar.k();
                enVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                en enVar2 = this.b;
                enVar2.k();
                enVar2.e = null;
                if (enVar2.N >= 0 && enVar2.M == -1) {
                    enVar2.N = -1L;
                }
                enVar2.x(false);
                enVar2.t();
                return;
            case 5:
                en enVar3 = this.b;
                if (!enVar3.d0 && !enVar3.x && !enVar3.D0 && enVar3.E0 == null) {
                    enVar3.h0 = (float) System.currentTimeMillis();
                    if (z99.U0 == null) {
                        z99.k();
                    }
                    enVar3.D0 = true;
                    enVar3.e = null;
                    ol0.A++;
                    dr3 dr3Var = z99.U0;
                    cn cnVar = new cn(enVar3, (byte) 9);
                    enVar3.E0 = cnVar;
                    dr3Var.postRunnable(cnVar);
                    return;
                }
                return;
            case 6:
                en enVar4 = this.b;
                enVar4.k();
                if (enVar4.v0 != null && enVar4.O) {
                    gf4.H(enVar4.K).b0(enVar4.v0.c, false, false);
                }
                int i2 = enVar4.P;
                if (i2 <= 0) {
                    enVar4.O = true;
                } else {
                    enVar4.P = i2 - 1;
                }
                if (!enVar4.G) {
                    enVar4.F = true;
                } else {
                    enVar4.G = false;
                }
                enVar4.e = null;
                if (enVar4.N >= 0) {
                    enVar4.r = enVar4.w;
                    enVar4.s = null;
                } else if (!enVar4.b) {
                    enVar4.r = enVar4.w;
                } else if (enVar4.r == null) {
                    bn bnVar = enVar4.s;
                    if (bnVar == null) {
                        enVar4.r = enVar4.w;
                    } else {
                        enVar4.r = bnVar;
                        enVar4.s = enVar4.w;
                    }
                } else {
                    enVar4.s = enVar4.w;
                }
                enVar4.w = null;
                if (enVar4.Q) {
                    enVar4.Q = false;
                    enVar4.z0++;
                    enVar4.j();
                }
                if (enVar4.d[3] < enVar4.c) {
                    float f = enVar4.h0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    enVar4.c = i;
                }
                if (enVar4.N >= 0 && enVar4.M == -1) {
                    enVar4.N = -1L;
                }
                enVar4.c = enVar4.d[3];
                Iterator it = enVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!enVar4.c0 && enVar4.E) || (enVar4.n == null && enVar4.r != null)) {
                    enVar4.t();
                }
                enVar4.x(false);
                return;
            case 7:
                en enVar5 = this.b;
                if (enVar5.d0) {
                    am.f3(enVar5.G0);
                    return;
                }
                if (!enVar5.y && enVar5.e0 == null) {
                    enVar5.e0 = AnimatedFileNative.a(enVar5.H.getAbsolutePath(), enVar5.d, enVar5.K, enVar5.I, enVar5.v0, false);
                    if (enVar5.e0 == null && (!enVar5.o0 || enVar5.H0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    enVar5.f0 = z3;
                    if (enVar5.e0 != null) {
                        int[] iArr = enVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            enVar5.e0.f();
                            enVar5.e0 = null;
                        }
                    }
                    enVar5.d();
                    enVar5.E();
                    if (enVar5.o0 && enVar5.e0 == null) {
                        int i3 = enVar5.H0;
                        enVar5.H0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            enVar5.y = z4;
                            am.f3(new cn(enVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    enVar5.y = z4;
                    am.f3(new cn(enVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                if (enVar5.A0 != null) {
                    if (enVar5.w == null) {
                        if (!enVar5.h.isEmpty()) {
                            enVar5.w = (bn) enVar5.h.remove(0);
                        } else {
                            enVar5.w = new bn(Bitmap.createBitmap(enVar5.k0, enVar5.j0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (enVar5.B0 == null) {
                        enVar5.B0 = new Object();
                    }
                    System.currentTimeMillis();
                    o40 o40Var = enVar5.B0;
                    int i4 = o40Var.a;
                    ol0 ol0Var = enVar5.A0;
                    int g = ol0Var.g(ol0Var.i, enVar5.w.b);
                    o40Var.a = ol0Var.i;
                    if (ol0Var.q && !ol0Var.e.isEmpty()) {
                        int i5 = ol0Var.i + 1;
                        ol0Var.i = i5;
                        if (i5 >= ol0Var.e.size()) {
                            ol0Var.i = 0;
                        }
                    }
                    if (g != -1 && enVar5.B0.a < i4) {
                        enVar5.Q = true;
                    }
                    int[] iArr2 = enVar5.d;
                    bn bnVar2 = enVar5.w;
                    int max = enVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, enVar5.A0.e.size()));
                    bnVar2.e = max;
                    iArr2[3] = max;
                    enVar5.w.f = false;
                    if (enVar5.A0.h()) {
                        am.f3(enVar5.F0);
                    }
                    if (g == -1) {
                        am.f3(enVar5.C0);
                        return;
                    } else {
                        am.f3(enVar5.G0);
                        return;
                    }
                }
                if (enVar5.e0 == null) {
                    int[] iArr3 = enVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        am.f3(enVar5.C0);
                        return;
                    }
                }
                if (enVar5.w == null) {
                    int[] iArr4 = enVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!enVar5.h.isEmpty()) {
                            enVar5.w = (bn) enVar5.h.remove(0);
                        } else {
                            int[] iArr5 = enVar5.d;
                            float f2 = enVar5.n0;
                            enVar5.w = new bn(Bitmap.createBitmap((int) (iArr5[0] * f2), (int) (iArr5[1] * f2), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (enVar5.M >= 0) {
                    enVar5.d[3] = (int) enVar5.M;
                    long j = enVar5.M;
                    synchronized (enVar5.R) {
                        enVar5.M = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = enVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    enVar5.e0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (enVar5.w != null) {
                    System.currentTimeMillis();
                    if (enVar5.e0.c(enVar5.w.b, false, enVar5.h0, enVar5.i0, enVar5.l0) == 0) {
                        am.f3(enVar5.C0);
                        return;
                    }
                    if (!enVar5.f) {
                        if (enVar5.e0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        enVar5.f = z2;
                    }
                    int i6 = enVar5.d[3];
                    if (i6 < enVar5.c) {
                        enVar5.Q = true;
                    }
                    if (z) {
                        enVar5.c = i6;
                    }
                    bn bnVar3 = enVar5.w;
                    bnVar3.e = i6;
                    if (enVar5.e0.a[6] == 1) {
                        z5 = true;
                    }
                    bnVar3.f = z5;
                }
                am.f3(enVar5.G0);
                return;
            case 8:
                en enVar6 = this.b;
                lg9 lg9Var = enVar6.t0;
                Iterator it2 = lg9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = enVar6.s0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((lg9Var.isEmpty() || enVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                en enVar7 = this.b;
                try {
                    enVar7.A0.c();
                } catch (Throwable th2) {
                    lf4.g(th2, true);
                }
                am.f3(new cn(enVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
