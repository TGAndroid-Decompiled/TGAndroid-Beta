package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class sab extends xe9 {
    public int c;
    public final abb d;

    public sab(abb abbVar) {
        this.d = abbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        abb abbVar = this.d;
        xab[] xabVarArr = abbVar.h3;
        if (xabVarArr == null) {
            length = 0;
        } else {
            length = xabVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            ly8 ly8Var = abbVar.u3;
            if (ly8Var != null) {
                ly8Var.requestLayout();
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
    public final void t(zf9 zf9Var, int i) {
        abb abbVar;
        xab[] xabVarArr;
        boolean z = true;
        if (zf9Var.f == 1 && (xabVarArr = (abbVar = this.d).h3) != null) {
            int i2 = i - 1;
            xab xabVar = xabVarArr[i2];
            final wab wabVar = (wab) zf9Var.a;
            if (abbVar.v3 != i2) {
                z = false;
            }
            wabVar.getClass();
            if (!TextUtils.isEmpty(xabVar.d)) {
                wabVar.setContentDescription(xabVar.d);
            } else if (!TextUtils.isEmpty(xabVar.a)) {
                wabVar.setContentDescription(xabVar.a);
            } else {
                wabVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = wabVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                wabVar.H = null;
            }
            wabVar.setImageResource(0);
            wabVar.a();
            final boolean I1 = wabVar.I.I1();
            wabVar.x = false;
            wabVar.E = 1.0f;
            pm.g(djc.t0).b(xabVar.c, new mm() {
                @Override
                public final void a(TLRPC.Document document) {
                    wab wabVar2 = wab.this;
                    wabVar2.setOnlyLastFrame(!I1);
                    wabVar2.g(24, 24, document);
                    wabVar2.d();
                }
            });
            am.g3(new lab(wabVar, (byte) 2), 60L);
            wabVar.l(z, false);
            wabVar.setAlpha(abbVar.x3);
            wabVar.setScaleX(abbVar.x3);
            wabVar.setScaleY(abbVar.x3);
            wabVar.j();
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        wab wabVar;
        abb abbVar = this.d;
        if (i == 0) {
            ly8 ly8Var = new ly8((byte) 11, abbVar.getContext(), this);
            abbVar.u3 = ly8Var;
            wabVar = ly8Var;
        } else {
            wabVar = new wab(abbVar, abbVar.getContext());
        }
        return new zf9(wabVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z = true;
        if (zf9Var.f == 1) {
            wab wabVar = (wab) zf9Var.a;
            if (this.d.v3 != zf9Var.b() - 1) {
                z = false;
            }
            wabVar.l(z, false);
            wabVar.j();
        }
    }
}
