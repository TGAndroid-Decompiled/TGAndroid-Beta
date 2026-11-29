package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class jn implements Runnable {
    public final byte a;
    public final ln b;

    public jn(ln lnVar, byte b) {
        this.a = b;
        this.b = lnVar;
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
                ln lnVar = this.b;
                if (lnVar.E0 != null) {
                    el0.c();
                    lnVar.E0 = null;
                }
                lnVar.D0 = false;
                lnVar.k();
                lnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                ln lnVar2 = this.b;
                lnVar2.k();
                lnVar2.e = null;
                if (lnVar2.N >= 0 && lnVar2.M == -1) {
                    lnVar2.N = -1L;
                }
                lnVar2.x(false);
                lnVar2.t();
                return;
            case 5:
                ln lnVar3 = this.b;
                if (!lnVar3.d0 && !lnVar3.x && !lnVar3.D0 && lnVar3.E0 == null) {
                    lnVar3.h0 = (float) System.currentTimeMillis();
                    if (q49.U0 == null) {
                        q49.U0 = new bq3("cache generator queue", true);
                    }
                    lnVar3.D0 = true;
                    lnVar3.e = null;
                    el0.A++;
                    bq3 bq3Var = q49.U0;
                    jn jnVar = new jn(lnVar3, (byte) 9);
                    lnVar3.E0 = jnVar;
                    bq3Var.postRunnable(jnVar);
                    return;
                }
                return;
            case 6:
                ln lnVar4 = this.b;
                lnVar4.k();
                if (lnVar4.v0 != null && lnVar4.O) {
                    ad4.G(lnVar4.K).Z(lnVar4.v0.c, false, false);
                }
                int i2 = lnVar4.P;
                if (i2 <= 0) {
                    lnVar4.O = true;
                } else {
                    lnVar4.P = i2 - 1;
                }
                if (!lnVar4.G) {
                    lnVar4.F = true;
                } else {
                    lnVar4.G = false;
                }
                lnVar4.e = null;
                if (lnVar4.N >= 0) {
                    lnVar4.r = lnVar4.w;
                    lnVar4.s = null;
                } else if (!lnVar4.b) {
                    lnVar4.r = lnVar4.w;
                } else if (lnVar4.r == null) {
                    in inVar = lnVar4.s;
                    if (inVar == null) {
                        lnVar4.r = lnVar4.w;
                    } else {
                        lnVar4.r = inVar;
                        lnVar4.s = lnVar4.w;
                    }
                } else {
                    lnVar4.s = lnVar4.w;
                }
                lnVar4.w = null;
                if (lnVar4.Q) {
                    lnVar4.Q = false;
                    lnVar4.z0++;
                    lnVar4.j();
                }
                if (lnVar4.d[3] < lnVar4.c) {
                    float f = lnVar4.h0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    lnVar4.c = i;
                }
                if (lnVar4.N >= 0 && lnVar4.M == -1) {
                    lnVar4.N = -1L;
                }
                lnVar4.c = lnVar4.d[3];
                Iterator it = lnVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!lnVar4.c0 && lnVar4.E) || (lnVar4.n == null && lnVar4.r != null)) {
                    lnVar4.t();
                }
                lnVar4.x(false);
                return;
            case 7:
                ln lnVar5 = this.b;
                if (lnVar5.d0) {
                    hm.c3(lnVar5.G0);
                    return;
                }
                if (!lnVar5.y && lnVar5.e0 == null) {
                    lnVar5.e0 = AnimatedFileNative.a(lnVar5.H.getAbsolutePath(), lnVar5.d, lnVar5.K, lnVar5.I, lnVar5.v0, false);
                    if (lnVar5.e0 == null && (!lnVar5.o0 || lnVar5.H0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    lnVar5.f0 = z3;
                    if (lnVar5.e0 != null) {
                        int[] iArr = lnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            lnVar5.e0.f();
                            lnVar5.e0 = null;
                        }
                    }
                    lnVar5.d();
                    lnVar5.E();
                    if (lnVar5.o0 && lnVar5.e0 == null) {
                        int i3 = lnVar5.H0;
                        lnVar5.H0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            lnVar5.y = z4;
                            hm.c3(new jn(lnVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    lnVar5.y = z4;
                    hm.c3(new jn(lnVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
                if (lnVar5.A0 != null) {
                    if (lnVar5.w == null) {
                        if (!lnVar5.h.isEmpty()) {
                            lnVar5.w = (in) lnVar5.h.remove(0);
                        } else {
                            lnVar5.w = new in(Bitmap.createBitmap(lnVar5.k0, lnVar5.j0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (lnVar5.B0 == null) {
                        lnVar5.B0 = new Object();
                    }
                    System.currentTimeMillis();
                    g40 g40Var = lnVar5.B0;
                    int i4 = g40Var.a;
                    el0 el0Var = lnVar5.A0;
                    int f2 = el0Var.f(el0Var.i, lnVar5.w.b);
                    g40Var.a = el0Var.i;
                    if (el0Var.q && !el0Var.e.isEmpty()) {
                        int i5 = el0Var.i + 1;
                        el0Var.i = i5;
                        if (i5 >= el0Var.e.size()) {
                            el0Var.i = 0;
                        }
                    }
                    if (f2 != -1 && lnVar5.B0.a < i4) {
                        lnVar5.Q = true;
                    }
                    int[] iArr2 = lnVar5.d;
                    in inVar2 = lnVar5.w;
                    int max = lnVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, lnVar5.A0.e.size()));
                    inVar2.e = max;
                    iArr2[3] = max;
                    lnVar5.w.f = false;
                    if (lnVar5.A0.g()) {
                        hm.c3(lnVar5.F0);
                    }
                    if (f2 == -1) {
                        hm.c3(lnVar5.C0);
                        return;
                    } else {
                        hm.c3(lnVar5.G0);
                        return;
                    }
                }
                if (lnVar5.e0 == null) {
                    int[] iArr3 = lnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        hm.c3(lnVar5.C0);
                        return;
                    }
                }
                if (lnVar5.w == null) {
                    int[] iArr4 = lnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!lnVar5.h.isEmpty()) {
                            lnVar5.w = (in) lnVar5.h.remove(0);
                        } else {
                            int[] iArr5 = lnVar5.d;
                            float f3 = lnVar5.n0;
                            lnVar5.w = new in(Bitmap.createBitmap((int) (iArr5[0] * f3), (int) (iArr5[1] * f3), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (lnVar5.M >= 0) {
                    lnVar5.d[3] = (int) lnVar5.M;
                    long j = lnVar5.M;
                    synchronized (lnVar5.R) {
                        lnVar5.M = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = lnVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    lnVar5.e0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (lnVar5.w != null) {
                    System.currentTimeMillis();
                    if (lnVar5.e0.c(lnVar5.w.b, false, lnVar5.h0, lnVar5.i0, lnVar5.l0) == 0) {
                        hm.c3(lnVar5.C0);
                        return;
                    }
                    if (!lnVar5.f) {
                        if (lnVar5.e0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lnVar5.f = z2;
                    }
                    int i6 = lnVar5.d[3];
                    if (i6 < lnVar5.c) {
                        lnVar5.Q = true;
                    }
                    if (z) {
                        lnVar5.c = i6;
                    }
                    in inVar3 = lnVar5.w;
                    inVar3.e = i6;
                    if (lnVar5.e0.a[6] == 1) {
                        z5 = true;
                    }
                    inVar3.f = z5;
                }
                hm.c3(lnVar5.G0);
                return;
            case 8:
                ln lnVar6 = this.b;
                jb9 jb9Var = lnVar6.t0;
                Iterator it2 = jb9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = lnVar6.s0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((jb9Var.isEmpty() || lnVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                ln lnVar7 = this.b;
                lnVar7.A0.b();
                hm.c3(new jn(lnVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
