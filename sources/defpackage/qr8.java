package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class qr8 implements aqc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public qr8(KeyEvent.Callback callback, Object obj, byte b) {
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
                tr8 tr8Var = (tr8) callback;
                ArrayList arrayList = tr8Var.j1;
                if (((ps8) arrayList.get(i)).a == 0) {
                    tr8Var.D1.setTitle(fg6.M0(2131751307, null));
                    tr8Var.D1.requestLayout();
                } else if (((ps8) arrayList.get(i)).a == 14) {
                    tr8Var.D1.setTitle(fg6.M0(2131743402, null));
                    tr8Var.D1.requestLayout();
                } else if (((ps8) arrayList.get(i)).a == 40) {
                    tr8Var.D1.setTitle(fg6.M0(2131750795, null));
                    tr8Var.D1.requestLayout();
                } else if (((ps8) arrayList.get(i)).a == 28) {
                    tr8Var.D1.setTitle(fg6.M0(2131743847, null));
                    tr8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                dkb dkbVar = (dkb) this.b;
                tjb tjbVar = (tjb) callback;
                dd8 currentPeerView = tjbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    zc8 zc8Var = tjbVar.C0;
                    ujb ujbVar = (ujb) zc8Var;
                    ujbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    tjbVar.F();
                    zjb zjbVar = dkbVar.u0;
                    if (zjbVar != null) {
                        if (i < 3) {
                            zjbVar.h(false);
                            return;
                        } else if (i > tjbVar.A0.b() - 4) {
                            dkbVar.u0.h(true);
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
                cy0 cy0Var = (cy0) this.b;
                cy0Var.b = f;
                cy0Var.c = i;
                cy0Var.invalidate();
                tr8 tr8Var = (tr8) callback;
                tr8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                tr8Var.x1 = i3;
                tr8Var.y1 = f;
                d();
                return;
            default:
                tjb tjbVar = (tjb) callback;
                tjbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                tjbVar.K0 = i4;
                tjbVar.L0 = f;
                long j = uic.h(tjbVar.z0).n;
                int i5 = tjbVar.J0;
                if (i5 >= 0 && (tjbVar.y0 != null ? tjbVar.x0 == j : !(i5 >= tjbVar.B0.size() || ((Long) tjbVar.B0.get(tjbVar.J0)).longValue() != j))) {
                    ((ujb) tjbVar.C0).d(1.0f - tjbVar.L0);
                    return;
                }
                int i6 = tjbVar.K0;
                if (i6 >= 0 && (tjbVar.y0 != null ? tjbVar.x0 == j : !(i6 >= tjbVar.B0.size() || ((Long) tjbVar.B0.get(tjbVar.K0)).longValue() != j))) {
                    ((ujb) tjbVar.C0).d(tjbVar.L0);
                    return;
                }
                ((ujb) tjbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                tjb tjbVar = (tjb) this.c;
                ((ujb) tjbVar.C0).d.U();
                Runnable runnable = tjbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    tjbVar.H0 = null;
                }
                tjbVar.G0 = i;
                dkb dkbVar = tjbVar.S0;
                if (dkbVar.o0.G0 == 1) {
                    ul.r(dkbVar.b1);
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
        tr8 tr8Var = (tr8) this.c;
        pr8 pr8Var = tr8Var.n1;
        ArrayList arrayList = tr8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= pr8Var.getChildCount()) {
                break;
            }
            sr8 sr8Var = (sr8) pr8Var.getChildAt(i);
            if (!tr8Var.r1 || !(sr8Var.f instanceof hr8)) {
                int i2 = sr8Var.a;
                i18 i18Var = sr8Var.e;
                if (i2 == tr8Var.w1) {
                    f = (-sr8Var.getMeasuredWidth()) * tr8Var.y1;
                    i18Var.setOffset(f);
                } else if (i2 == tr8Var.x1) {
                    f = ((-sr8Var.getMeasuredWidth()) * tr8Var.y1) + sr8Var.getMeasuredWidth();
                    i18Var.setOffset(f);
                } else {
                    i18Var.setOffset(sr8Var.getMeasuredWidth());
                }
            }
            if (sr8Var.f instanceof hr8) {
                sr8Var.setTranslationX(-f);
                sr8Var.b.setTranslationX(f);
                sr8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = tr8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((ps8) arrayList.get(tr8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = tr8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((ps8) arrayList.get(tr8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                tr8Var.l1 = 1.0f;
                float f2 = tr8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                tr8Var.k1 = f;
                tr8Var.m1 = true;
            } else {
                f = 1.0f - tr8Var.y1;
                tr8Var.k1 = f;
                tr8Var.l1 = f;
                tr8Var.m1 = true;
            }
        } else if (z2) {
            f = tr8Var.y1;
            tr8Var.k1 = f;
            tr8Var.l1 = f;
            tr8Var.m1 = false;
        } else {
            tr8Var.k1 = 0.0f;
            tr8Var.l1 = 0.0f;
            tr8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != tr8Var.A1) {
            tr8Var.A1 = i5;
            tr8Var.o1.invalidate();
            ul.e3(new dk8(this, (byte) 10));
        }
    }

    private final void e(int i) {
    }
}
