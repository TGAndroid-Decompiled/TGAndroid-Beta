package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class gn8 implements flc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public gn8(byte b, KeyEvent.Callback callback, Object obj) {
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
                jn8 jn8Var = (jn8) callback;
                ArrayList arrayList = jn8Var.n1;
                if (((fo8) arrayList.get(i)).a == 0) {
                    jn8Var.H1.setTitle(nd6.M0(2131751282, null));
                    jn8Var.H1.requestLayout();
                } else if (((fo8) arrayList.get(i)).a == 14) {
                    jn8Var.H1.setTitle(nd6.M0(2131743428, null));
                    jn8Var.H1.requestLayout();
                } else if (((fo8) arrayList.get(i)).a == 40) {
                    jn8Var.H1.setTitle(nd6.M0(2131750770, null));
                    jn8Var.H1.requestLayout();
                } else if (((fo8) arrayList.get(i)).a == 28) {
                    jn8Var.H1.setTitle(nd6.M0(2131743873, null));
                    jn8Var.H1.requestLayout();
                }
                d();
                return;
            default:
                lfb lfbVar = (lfb) this.b;
                bfb bfbVar = (bfb) callback;
                x88 currentPeerView = bfbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    s88 s88Var = bfbVar.C0;
                    cfb cfbVar = (cfb) s88Var;
                    cfbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    bfbVar.F();
                    hfb hfbVar = lfbVar.u0;
                    if (hfbVar != null) {
                        if (i < 3) {
                            hfbVar.j(false);
                            return;
                        } else if (i > bfbVar.A0.b() - 4) {
                            lfbVar.u0.j(true);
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
                yx0 yx0Var = (yx0) this.b;
                yx0Var.b = f;
                yx0Var.c = i;
                yx0Var.invalidate();
                jn8 jn8Var = (jn8) callback;
                jn8Var.A1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                jn8Var.B1 = i3;
                jn8Var.C1 = f;
                d();
                return;
            default:
                bfb bfbVar = (bfb) callback;
                bfbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                bfbVar.K0 = i4;
                bfbVar.L0 = f;
                long j = aec.h(bfbVar.z0).n;
                int i5 = bfbVar.J0;
                if (i5 >= 0 && (bfbVar.y0 != null ? bfbVar.x0 == j : !(i5 >= bfbVar.B0.size() || ((Long) bfbVar.B0.get(bfbVar.J0)).longValue() != j))) {
                    ((cfb) bfbVar.C0).d(1.0f - bfbVar.L0);
                    return;
                }
                int i6 = bfbVar.K0;
                if (i6 >= 0 && (bfbVar.y0 != null ? bfbVar.x0 == j : !(i6 >= bfbVar.B0.size() || ((Long) bfbVar.B0.get(bfbVar.K0)).longValue() != j))) {
                    ((cfb) bfbVar.C0).d(bfbVar.L0);
                    return;
                }
                ((cfb) bfbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                bfb bfbVar = (bfb) this.c;
                ((cfb) bfbVar.C0).d.U();
                Runnable runnable = bfbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    bfbVar.H0 = null;
                }
                bfbVar.G0 = i;
                lfb lfbVar = bfbVar.S0;
                if (lfbVar.o0.G0 == 1) {
                    hm.r(lfbVar.b1);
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
        jn8 jn8Var = (jn8) this.c;
        fn8 fn8Var = jn8Var.r1;
        ArrayList arrayList = jn8Var.n1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= fn8Var.getChildCount()) {
                break;
            }
            in8 in8Var = (in8) fn8Var.getChildAt(i);
            if (!jn8Var.v1 || !(in8Var.f instanceof xm8)) {
                int i2 = in8Var.a;
                cx7 cx7Var = in8Var.e;
                if (i2 == jn8Var.A1) {
                    f = (-in8Var.getMeasuredWidth()) * jn8Var.C1;
                    cx7Var.setOffset(f);
                } else if (i2 == jn8Var.B1) {
                    f = ((-in8Var.getMeasuredWidth()) * jn8Var.C1) + in8Var.getMeasuredWidth();
                    cx7Var.setOffset(f);
                } else {
                    cx7Var.setOffset(in8Var.getMeasuredWidth());
                }
            }
            if (in8Var.f instanceof xm8) {
                in8Var.setTranslationX(-f);
                in8Var.b.setTranslationX(f);
                in8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = jn8Var.A1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((fo8) arrayList.get(jn8Var.A1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = jn8Var.B1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((fo8) arrayList.get(jn8Var.B1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                jn8Var.p1 = 1.0f;
                float f2 = jn8Var.C1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                jn8Var.o1 = f;
                jn8Var.q1 = true;
            } else {
                f = 1.0f - jn8Var.C1;
                jn8Var.o1 = f;
                jn8Var.p1 = f;
                jn8Var.q1 = true;
            }
        } else if (z2) {
            f = jn8Var.C1;
            jn8Var.o1 = f;
            jn8Var.p1 = f;
            jn8Var.q1 = false;
        } else {
            jn8Var.o1 = 0.0f;
            jn8Var.p1 = 0.0f;
            jn8Var.q1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != jn8Var.E1) {
            jn8Var.E1 = i5;
            jn8Var.s1.invalidate();
            hm.c3(new aj8(this, (byte) 3));
        }
    }

    private final void e(int i) {
    }
}
