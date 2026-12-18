package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;
public final class en implements Runnable {
    public final byte a;
    public final gn b;

    public en(gn gnVar, byte b) {
        this.a = b;
        this.b = gnVar;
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
                gn gnVar = this.b;
                if (gnVar.F0 != null) {
                    em0.d();
                    gnVar.F0 = null;
                }
                gnVar.E0 = false;
                gnVar.k();
                gnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                gn gnVar2 = this.b;
                gnVar2.k();
                gnVar2.e = null;
                if (gnVar2.Q >= 0 && gnVar2.P == -1) {
                    gnVar2.Q = -1L;
                }
                gnVar2.x(false);
                gnVar2.t();
                return;
            case 5:
                gn gnVar3 = this.b;
                if (!gnVar3.g0 && !gnVar3.x && !gnVar3.E0 && gnVar3.F0 == null) {
                    gnVar3.k0 = (float) System.currentTimeMillis();
                    if (bi9.V0 == null) {
                        bi9.k();
                    }
                    gnVar3.E0 = true;
                    gnVar3.e = null;
                    em0.A++;
                    ju3 ju3Var = bi9.V0;
                    en enVar = new en(gnVar3, (byte) 9);
                    gnVar3.F0 = enVar;
                    ju3Var.postRunnable(enVar);
                    return;
                }
                return;
            case 6:
                gn gnVar4 = this.b;
                gnVar4.k();
                if (gnVar4.w0 != null && gnVar4.R) {
                    kj4.H(gnVar4.N).b0(gnVar4.w0.c, false, false);
                }
                int i2 = gnVar4.S;
                if (i2 <= 0) {
                    gnVar4.R = true;
                } else {
                    gnVar4.S = i2 - 1;
                }
                if (!gnVar4.J) {
                    gnVar4.I = true;
                } else {
                    gnVar4.J = false;
                }
                gnVar4.e = null;
                if (gnVar4.Q >= 0) {
                    gnVar4.r = gnVar4.w;
                    gnVar4.s = null;
                } else if (!gnVar4.b) {
                    gnVar4.r = gnVar4.w;
                } else if (gnVar4.r == null) {
                    dn dnVar = gnVar4.s;
                    if (dnVar == null) {
                        gnVar4.r = gnVar4.w;
                    } else {
                        gnVar4.r = dnVar;
                        gnVar4.s = gnVar4.w;
                    }
                } else {
                    gnVar4.s = gnVar4.w;
                }
                gnVar4.w = null;
                if (gnVar4.T) {
                    gnVar4.T = false;
                    gnVar4.A0++;
                    gnVar4.j();
                }
                if (gnVar4.d[3] < gnVar4.c) {
                    float f = gnVar4.k0;
                    if (f > 0.0f) {
                        i = (int) (f * 1000.0f);
                    } else {
                        i = 0;
                    }
                    gnVar4.c = i;
                }
                if (gnVar4.Q >= 0 && gnVar4.P == -1) {
                    gnVar4.Q = -1L;
                }
                gnVar4.c = gnVar4.d[3];
                Iterator it = gnVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!gnVar4.f0 && gnVar4.H) || (gnVar4.n == null && gnVar4.r != null)) {
                    gnVar4.t();
                }
                gnVar4.x(false);
                return;
            case 7:
                gn gnVar5 = this.b;
                if (gnVar5.g0) {
                    cm.f3(gnVar5.H0);
                    return;
                }
                if (!gnVar5.y && gnVar5.h0 == null) {
                    gnVar5.h0 = AnimatedFileNative.a(gnVar5.K.getAbsolutePath(), gnVar5.d, gnVar5.N, gnVar5.L, gnVar5.w0, false);
                    if (gnVar5.h0 == null && (!gnVar5.r0 || gnVar5.I0 > 15)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gnVar5.i0 = z3;
                    if (gnVar5.h0 != null) {
                        int[] iArr = gnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            gnVar5.h0.f();
                            gnVar5.h0 = null;
                        }
                    }
                    gnVar5.d();
                    gnVar5.E();
                    if (gnVar5.r0 && gnVar5.h0 == null) {
                        int i3 = gnVar5.I0;
                        gnVar5.I0 = i3 + 1;
                        if (i3 <= 15) {
                            z4 = false;
                            gnVar5.y = z4;
                            cm.f3(new en(gnVar5, (byte) 0));
                        }
                    }
                    z4 = true;
                    gnVar5.y = z4;
                    cm.f3(new en(gnVar5, (byte) 0));
                }
                try {
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                if (gnVar5.B0 != null) {
                    if (gnVar5.w == null) {
                        if (!gnVar5.h.isEmpty()) {
                            gnVar5.w = (dn) gnVar5.h.remove(0);
                        } else {
                            gnVar5.w = new dn(Bitmap.createBitmap(gnVar5.n0, gnVar5.m0, Bitmap.Config.ARGB_8888));
                        }
                    }
                    if (gnVar5.C0 == null) {
                        gnVar5.C0 = new Object();
                    }
                    System.currentTimeMillis();
                    z40 z40Var = gnVar5.C0;
                    int i4 = z40Var.a;
                    em0 em0Var = gnVar5.B0;
                    int g = em0Var.g(em0Var.i, gnVar5.w.b);
                    z40Var.a = em0Var.i;
                    if (em0Var.q && !em0Var.e.isEmpty()) {
                        int i5 = em0Var.i + 1;
                        em0Var.i = i5;
                        if (i5 >= em0Var.e.size()) {
                            em0Var.i = 0;
                        }
                    }
                    if (g != -1 && gnVar5.C0.a < i4) {
                        gnVar5.T = true;
                    }
                    int[] iArr2 = gnVar5.d;
                    dn dnVar2 = gnVar5.w;
                    int max = gnVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, gnVar5.B0.e.size()));
                    dnVar2.e = max;
                    iArr2[3] = max;
                    gnVar5.w.f = false;
                    if (gnVar5.B0.h()) {
                        cm.f3(gnVar5.G0);
                    }
                    if (g == -1) {
                        cm.f3(gnVar5.D0);
                        return;
                    } else {
                        cm.f3(gnVar5.H0);
                        return;
                    }
                }
                if (gnVar5.h0 == null) {
                    int[] iArr3 = gnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        cm.f3(gnVar5.D0);
                        return;
                    }
                }
                if (gnVar5.w == null) {
                    int[] iArr4 = gnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        if (!gnVar5.h.isEmpty()) {
                            gnVar5.w = (dn) gnVar5.h.remove(0);
                        } else {
                            int[] iArr5 = gnVar5.d;
                            float f2 = gnVar5.q0;
                            gnVar5.w = new dn(Bitmap.createBitmap((int) (iArr5[0] * f2), (int) (iArr5[1] * f2), Bitmap.Config.ARGB_8888));
                        }
                    }
                }
                if (gnVar5.P >= 0) {
                    gnVar5.d[3] = (int) gnVar5.P;
                    long j = gnVar5.P;
                    synchronized (gnVar5.U) {
                        gnVar5.P = -1L;
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = gnVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    gnVar5.h0.g(j, true);
                    z = true;
                } else {
                    z = false;
                }
                if (gnVar5.w != null) {
                    System.currentTimeMillis();
                    if (gnVar5.h0.c(gnVar5.w.b, false, gnVar5.k0, gnVar5.l0, gnVar5.o0) == 0) {
                        cm.f3(gnVar5.D0);
                        return;
                    }
                    if (!gnVar5.f) {
                        if (gnVar5.h0.a[7] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gnVar5.f = z2;
                    }
                    int i6 = gnVar5.d[3];
                    if (i6 < gnVar5.c) {
                        gnVar5.T = true;
                    }
                    if (z) {
                        gnVar5.c = i6;
                    }
                    dn dnVar3 = gnVar5.w;
                    dnVar3.e = i6;
                    if (gnVar5.h0.a[6] == 1) {
                        z5 = true;
                    }
                    dnVar3.f = z5;
                }
                cm.f3(gnVar5.H0);
                return;
            case 8:
                gn gnVar6 = this.b;
                oo9 oo9Var = gnVar6.u0;
                Iterator it2 = oo9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = gnVar6.t0;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if ((oo9Var.isEmpty() || gnVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                gn gnVar7 = this.b;
                try {
                    gnVar7.B0.c();
                } catch (Throwable th2) {
                    pj4.g(th2, true);
                }
                cm.f3(new en(gnVar7, (byte) 1));
                return;
        }
    }

    private final void a() {
    }
}
