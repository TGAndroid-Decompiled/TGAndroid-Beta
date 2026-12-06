package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class bab extends be9 {
    public int c;
    public final jab d;

    public bab(jab jabVar) {
        this.d = jabVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        jab jabVar = this.d;
        gab[] gabVarArr = jabVar.h3;
        if (gabVarArr == null) {
            length = 0;
        } else {
            length = gabVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            ox8 ox8Var = jabVar.u3;
            if (ox8Var != null) {
                ox8Var.requestLayout();
            }
            this.c = i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        jab jabVar;
        gab[] gabVarArr;
        boolean z = true;
        if (ef9Var.f == 1 && (gabVarArr = (jabVar = this.d).h3) != null) {
            int i2 = i - 1;
            gab gabVar = gabVarArr[i2];
            final fab fabVar = (fab) ef9Var.a;
            if (jabVar.v3 != i2) {
                z = false;
            }
            fabVar.getClass();
            if (!TextUtils.isEmpty(gabVar.d)) {
                fabVar.setContentDescription(gabVar.d);
            } else if (!TextUtils.isEmpty(gabVar.a)) {
                fabVar.setContentDescription(gabVar.a);
            } else {
                fabVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = fabVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                fabVar.H = null;
            }
            fabVar.setImageResource(0);
            fabVar.a();
            final boolean I1 = fabVar.I.I1();
            fabVar.x = false;
            fabVar.E = 1.0f;
            jm.g(uic.t0).b(gabVar.c, new gm() {
                @Override
                public final void a(TLRPC.Document document) {
                    fab fabVar2 = fab.this;
                    fabVar2.setOnlyLastFrame(!I1);
                    fabVar2.g(24, 24, document);
                    fabVar2.d();
                }
            });
            ul.f3(new kna(fabVar, (byte) 28), 60L);
            fabVar.l(z, false);
            fabVar.setAlpha(jabVar.x3);
            fabVar.setScaleX(jabVar.x3);
            fabVar.setScaleY(jabVar.x3);
            fabVar.j();
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        fab fabVar;
        jab jabVar = this.d;
        if (i == 0) {
            ox8 ox8Var = new ox8((byte) 11, jabVar.getContext(), this);
            jabVar.u3 = ox8Var;
            fabVar = ox8Var;
        } else {
            fabVar = new fab(jabVar, jabVar.getContext());
        }
        return new ef9(fabVar);
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean z = true;
        if (ef9Var.f == 1) {
            fab fabVar = (fab) ef9Var.a;
            if (this.d.v3 != ef9Var.b() - 1) {
                z = false;
            }
            fabVar.l(z, false);
            fabVar.j();
        }
    }
}
