package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class dkb extends an9 {
    public int c;
    public final lkb d;

    public dkb(lkb lkbVar) {
        this.d = lkbVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        lkb lkbVar = this.d;
        ikb[] ikbVarArr = lkbVar.k3;
        if (ikbVarArr == null) {
            length = 0;
        } else {
            length = ikbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            l69 l69Var = lkbVar.x3;
            if (l69Var != null) {
                l69Var.requestLayout();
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
    public final void t(co9 co9Var, int i) {
        lkb lkbVar;
        ikb[] ikbVarArr;
        boolean z = true;
        if (co9Var.f == 1 && (ikbVarArr = (lkbVar = this.d).k3) != null) {
            int i2 = i - 1;
            ikb ikbVar = ikbVarArr[i2];
            final hkb hkbVar = (hkb) co9Var.a;
            if (lkbVar.y3 != i2) {
                z = false;
            }
            hkbVar.getClass();
            if (!TextUtils.isEmpty(ikbVar.d)) {
                hkbVar.setContentDescription(ikbVar.d);
            } else if (!TextUtils.isEmpty(ikbVar.a)) {
                hkbVar.setContentDescription(ikbVar.a);
            } else {
                hkbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = hkbVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                hkbVar.K = null;
            }
            hkbVar.setImageResource(0);
            hkbVar.a();
            final boolean I1 = hkbVar.L.I1();
            hkbVar.x = false;
            hkbVar.H = 1.0f;
            rm.g(ztc.w0).b(ikbVar.c, new om() {
                @Override
                public final void a(TLRPC.Document document) {
                    hkb hkbVar2 = hkb.this;
                    hkbVar2.setOnlyLastFrame(!I1);
                    hkbVar2.g(24, 24, document);
                    hkbVar2.d();
                }
            });
            cm.g3(new ibb(hkbVar, (byte) 11), 60L);
            hkbVar.l(z, false);
            hkbVar.setAlpha(lkbVar.A3);
            hkbVar.setScaleX(lkbVar.A3);
            hkbVar.setScaleY(lkbVar.A3);
            hkbVar.j();
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        hkb hkbVar;
        lkb lkbVar = this.d;
        if (i == 0) {
            l69 l69Var = new l69((byte) 11, lkbVar.getContext(), this);
            lkbVar.x3 = l69Var;
            hkbVar = l69Var;
        } else {
            hkbVar = new hkb(lkbVar, lkbVar.getContext());
        }
        return new co9(hkbVar);
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z = true;
        if (co9Var.f == 1) {
            hkb hkbVar = (hkb) co9Var.a;
            if (this.d.y3 != co9Var.b() - 1) {
                z = false;
            }
            hkbVar.l(z, false);
            hkbVar.j();
        }
    }
}
