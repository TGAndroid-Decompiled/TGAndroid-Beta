package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class co implements Runnable {
    public final byte a;
    public final fo b;

    public co(fo foVar, byte b) {
        this.a = b;
        this.b = foVar;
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
                fo foVar = this.b;
                if (foVar.F0 != null) {
                    bn0.d();
                    foVar.F0 = null;
                }
                foVar.E0 = false;
                foVar.k();
                foVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                fo foVar2 = this.b;
                foVar2.k();
                foVar2.e = null;
                if (foVar2.Q >= 0 && foVar2.P == -1) {
                    foVar2.Q = -1L;
                }
                foVar2.x(false);
                foVar2.t();
                return;
            case 5:
                fo foVar3 = this.b;
                if (!foVar3.g0 && !foVar3.x && !foVar3.E0 && foVar3.F0 == null) {
                    foVar3.k0 = (float) System.currentTimeMillis();
                    if (qj9.V0 == null) {
                        qj9.k();
                    }
                    foVar3.E0 = true;
                    foVar3.e = null;
                    bn0.A++;
                    kv3 kv3Var = qj9.V0;
                    co coVar = new co(foVar3, (byte) 9);
                    foVar3.F0 = coVar;
                    kv3Var.postRunnable(coVar);
                    return;
                }
                return;
            case 6:
                fo foVar4 = this.b;
                foVar4.k();
                if (foVar4.w0 != null && foVar4.R) {
                    hk4.I(foVar4.N).c0(foVar4.w0.c, false, false);
                }
                int i2 = foVar4.S;
                if (i2 <= 0) {
                    foVar4.R = true;
                } else {
                    foVar4.S = i2 - 1;
                }
                if (!foVar4.J) {
                    foVar4.I = true;
                } else {
                    foVar4.J = false;
                }
                foVar4.e = null;
                if (foVar4.Q >= 0) {
                    foVar4.r = foVar4.w;
                    foVar4.s = null;
                } else if (!foVar4.b) {
                    foVar4.r = foVar4.w;
                } else if (foVar4.r == null) {
                    bo boVar = foVar4.s;
                    if (boVar == null) {
                        foVar4.r = foVar4.w;
                    } else {
                        foVar4.r = boVar;
                        foVar4.s = foVar4.w;
                    }
                } else {
                    foVar4.s = foVar4.w;
                }
                foVar4.w = null;
                if (foVar4.T) {
                    foVar4.T = false;
                    foVar4.A0++;
                    foVar4.j();
                }
                if (foVar4.d[3] < foVar4.c) {
                    float f = foVar4.k0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    foVar4.c = i;
                }
                if (foVar4.Q >= 0 && foVar4.P == -1) {
                    foVar4.Q = -1L;
                }
                foVar4.c = foVar4.d[3];
                Iterator it = foVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!foVar4.f0 && foVar4.H) || (foVar4.n == null && foVar4.r != null)) {
                    foVar4.t();
                }
                foVar4.x(false);
                return;
            case 7:
                fo foVar5 = this.b;
                if (foVar5.g0) {
                    an.h3(foVar5.H0);
                    return;
                }
                if (!foVar5.y && foVar5.h0 == null) {
                    foVar5.h0 = AnimatedFileNative.a(foVar5.K.getAbsolutePath(), foVar5.d, foVar5.N, foVar5.L, foVar5.w0, false);
                    if (foVar5.h0 == null && (!foVar5.r0 || foVar5.I0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    foVar5.i0 = z3;
                    if (foVar5.h0 != null) {
                        int[] iArr = foVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            foVar5.h0.f();
                            foVar5.h0 = null;
                        }
                    }
                    foVar5.d();
                    foVar5.E();
                    if (foVar5.r0 && foVar5.h0 == null) {
                        int i3 = foVar5.I0;
                        foVar5.I0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            foVar5.y = z4;
                            an.h3(new co(foVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    foVar5.y = z4;
                    an.h3(new co(foVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                if (foVar5.B0 != null) {
                    if (foVar5.w == null) {
                        if (!foVar5.h.isEmpty()) {
                            foVar5.w = (bo) foVar5.h.remove(0);
                        } else {
                            foVar5.w = new bo(Bitmap.createBitmap(foVar5.n0, foVar5.m0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (foVar5.C0 == null) {
                        foVar5.C0 = new Object();
                    }
                    System.currentTimeMillis();
                    x50 x50Var = foVar5.C0;
                    int i4 = x50Var.a;
                    bn0 bn0Var = foVar5.B0;
                    int g = bn0Var.g(bn0Var.i, foVar5.w.b);
                    x50Var.a = bn0Var.i;
                    if (bn0Var.q && !bn0Var.e.isEmpty()) {
                        int i5 = bn0Var.i + 1;
                        bn0Var.i = i5;
                        if (i5 >= bn0Var.e.size()) {
                            bn0Var.i = 0;
                        }
                    }
                    if (g != -1 && foVar5.C0.a < i4) {
                        foVar5.T = true;
                    }
                    int[] iArr2 = foVar5.d;
                    bo boVar2 = foVar5.w;
                    int max = foVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, foVar5.B0.e.size()));
                    boVar2.e = max;
                    iArr2[3] = max;
                    foVar5.w.f = false;
                    if (foVar5.B0.h()) {
                        an.h3(foVar5.G0);
                    }
                    if (g == -1) {
                        an.h3(foVar5.D0);
                        return;
                    } else {
                        an.h3(foVar5.H0);
                        return;
                    }
                }
                if (foVar5.h0 == null) {
                    int[] iArr3 = foVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        an.h3(foVar5.D0);
                        return;
                    }
                }
                if (foVar5.w == null) {
                    int[] iArr4 = foVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!foVar5.h.isEmpty()) {
                            foVar5.w = (bo) foVar5.h.remove(0);
                        } else {
                            int[] iArr5 = foVar5.d;
                            float f2 = foVar5.q0;
                            foVar5.w = new bo(Bitmap.createBitmap((int) (iArr5[0] * f2), (int) (iArr5[1] * f2), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (foVar5.P >= 0) {
                    foVar5.d[3] = (int) foVar5.P;
                    long j = foVar5.P;
                    synchronized (foVar5.U) {
                        foVar5.P = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = foVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    foVar5.h0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (foVar5.w != null) {
                    System.currentTimeMillis();
                    if (foVar5.h0.c(foVar5.w.b, false, foVar5.k0, foVar5.l0, foVar5.o0) == 0) {
                        an.h3(foVar5.D0);
                        return;
                    }
                    if (!foVar5.f) {
                        if (foVar5.h0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        foVar5.f = z2;
                    }
                    int i6 = foVar5.d[3];
                    if (i6 < foVar5.c) {
                        foVar5.T = true;
                    }
                    if (z) {
                        foVar5.c = i6;
                    }
                    bo boVar3 = foVar5.w;
                    boVar3.e = i6;
                    if (foVar5.h0.a[6] == 1) {
                        z5 = true;
                    }
                    boVar3.f = z5;
                }
                an.h3(foVar5.H0);
                return;
            case 8:
                fo foVar6 = this.b;
                bq9 bq9Var = foVar6.u0;
                Iterator it2 = bq9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = foVar6.t0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((bq9Var.isEmpty() || foVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                fo foVar7 = this.b;
                try {
                    foVar7.B0.c();
                } catch (Throwable th2) {
                    mk4.g(th2, true);
                }
                an.h3(new co(foVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
