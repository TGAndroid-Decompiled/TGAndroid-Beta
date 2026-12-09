package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class vs8 implements uqc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public vs8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                ys8 ys8Var = (ys8) callback;
                ArrayList arrayList = ys8Var.j1;
                if (((ut8) arrayList.get(i)).a == 0) {
                    ys8Var.D1.setTitle(kh6.M0(2131751307, null));
                    ys8Var.D1.requestLayout();
                } else if (((ut8) arrayList.get(i)).a == 14) {
                    ys8Var.D1.setTitle(kh6.M0(2131743393, null));
                    ys8Var.D1.requestLayout();
                } else if (((ut8) arrayList.get(i)).a == 40) {
                    ys8Var.D1.setTitle(kh6.M0(2131750795, null));
                    ys8Var.D1.requestLayout();
                } else if (((ut8) arrayList.get(i)).a == 28) {
                    ys8Var.D1.setTitle(kh6.M0(2131743838, null));
                    ys8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                zkb zkbVar = (zkb) this.b;
                pkb pkbVar = (pkb) callback;
                ie8 currentPeerView = pkbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ee8 ee8Var = pkbVar.C0;
                    qkb qkbVar = (qkb) ee8Var;
                    qkbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    pkbVar.F();
                    vkb vkbVar = zkbVar.u0;
                    if (vkbVar != null) {
                        if (i < 3) {
                            vkbVar.h(false);
                            return;
                        } else if (i > pkbVar.A0.b() - 4) {
                            zkbVar.u0.h(true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        int i3;
        int i4;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                ys8 ys8Var = (ys8) callback;
                ys8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                ys8Var.x1 = i3;
                ys8Var.y1 = f;
                d();
                return;
            default:
                pkb pkbVar = (pkb) callback;
                pkbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                pkbVar.K0 = i4;
                pkbVar.L0 = f;
                long j = njc.h(pkbVar.z0).n;
                int i5 = pkbVar.J0;
                if (i5 >= 0 && (pkbVar.y0 != null ? pkbVar.x0 == j : !(i5 >= pkbVar.B0.size() || ((Long) pkbVar.B0.get(pkbVar.J0)).longValue() != j))) {
                    ((qkb) pkbVar.C0).d(1.0f - pkbVar.L0);
                    return;
                }
                int i6 = pkbVar.K0;
                if (i6 >= 0 && (pkbVar.y0 != null ? pkbVar.x0 == j : !(i6 >= pkbVar.B0.size() || ((Long) pkbVar.B0.get(pkbVar.K0)).longValue() != j))) {
                    ((qkb) pkbVar.C0).d(pkbVar.L0);
                    return;
                }
                ((qkb) pkbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                pkb pkbVar = (pkb) this.c;
                ((qkb) pkbVar.C0).d.U();
                Runnable runnable = pkbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    pkbVar.H0 = null;
                }
                pkbVar.G0 = i;
                zkb zkbVar = pkbVar.S0;
                if (zkbVar.o0.G0 == 1) {
                    bm.r(zkbVar.b1);
                    return;
                }
                return;
        }
    }

    public final void d() {
        float f;
        boolean z;
        boolean z2;
        byte b;
        byte b2;
        ys8 ys8Var = (ys8) this.c;
        us8 us8Var = ys8Var.n1;
        ArrayList arrayList = ys8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= us8Var.getChildCount()) {
                break;
            }
            xs8 xs8Var = (xs8) us8Var.getChildAt(i);
            if (!ys8Var.r1 || !(xs8Var.f instanceof ms8)) {
                int i2 = xs8Var.a;
                n28 n28Var = xs8Var.e;
                if (i2 == ys8Var.w1) {
                    f = (-xs8Var.getMeasuredWidth()) * ys8Var.y1;
                    n28Var.setOffset(f);
                } else if (i2 == ys8Var.x1) {
                    f = ((-xs8Var.getMeasuredWidth()) * ys8Var.y1) + xs8Var.getMeasuredWidth();
                    n28Var.setOffset(f);
                } else {
                    n28Var.setOffset(xs8Var.getMeasuredWidth());
                }
            }
            if (xs8Var.f instanceof ms8) {
                xs8Var.setTranslationX(-f);
                xs8Var.b.setTranslationX(f);
                xs8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = ys8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((ut8) arrayList.get(ys8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = ys8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((ut8) arrayList.get(ys8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                ys8Var.l1 = 1.0f;
                float f2 = ys8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                ys8Var.k1 = f;
                ys8Var.m1 = true;
            } else {
                f = 1.0f - ys8Var.y1;
                ys8Var.k1 = f;
                ys8Var.l1 = f;
                ys8Var.m1 = true;
            }
        } else if (z2) {
            f = ys8Var.y1;
            ys8Var.k1 = f;
            ys8Var.l1 = f;
            ys8Var.m1 = false;
        } else {
            ys8Var.k1 = 0.0f;
            ys8Var.l1 = 0.0f;
            ys8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != ys8Var.A1) {
            ys8Var.A1 = i5;
            ys8Var.o1.invalidate();
            bm.f3(new mk8(this, (byte) 14));
        }
    }

    private final void e(int i) {
    }
}
