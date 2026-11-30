package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class g6b extends qa9 {
    public int c;
    public final o6b d;

    public g6b(o6b o6bVar) {
        this.d = o6bVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        o6b o6bVar = this.d;
        l6b[] l6bVarArr = o6bVar.g3;
        if (l6bVarArr == null) {
            length = 0;
        } else {
            length = l6bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            eu8 eu8Var = o6bVar.t3;
            if (eu8Var != null) {
                eu8Var.requestLayout();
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
    public final void t(ub9 ub9Var, int i) {
        o6b o6bVar;
        l6b[] l6bVarArr;
        boolean z = true;
        if (ub9Var.f == 1 && (l6bVarArr = (o6bVar = this.d).g3) != null) {
            int i2 = i - 1;
            l6b l6bVar = l6bVarArr[i2];
            final k6b k6bVar = (k6b) ub9Var.a;
            if (o6bVar.u3 != i2) {
                z = false;
            }
            k6bVar.getClass();
            if (!TextUtils.isEmpty(l6bVar.d)) {
                k6bVar.setContentDescription(l6bVar.d);
            } else if (!TextUtils.isEmpty(l6bVar.a)) {
                k6bVar.setContentDescription(l6bVar.a);
            } else {
                k6bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = k6bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                k6bVar.H = null;
            }
            k6bVar.setImageResource(0);
            k6bVar.a();
            final boolean E1 = k6bVar.I.E1();
            k6bVar.x = false;
            k6bVar.E = 1.0f;
            wl.g(wec.t0).b(l6bVar.c, new tl() {
                @Override
                public final void a(TLRPC.Document document) {
                    k6b k6bVar2 = k6b.this;
                    k6bVar2.setOnlyLastFrame(!E1);
                    k6bVar2.g(24, 24, document);
                    k6bVar2.d();
                }
            });
            hl.e3(new lqa(k6bVar, (byte) 20), 60L);
            k6bVar.l(z, false);
            k6bVar.setAlpha(o6bVar.w3);
            k6bVar.setScaleX(o6bVar.w3);
            k6bVar.setScaleY(o6bVar.w3);
            k6bVar.j();
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        k6b k6bVar;
        o6b o6bVar = this.d;
        if (i == 0) {
            eu8 eu8Var = new eu8((byte) 11, o6bVar.getContext(), this);
            o6bVar.t3 = eu8Var;
            k6bVar = eu8Var;
        } else {
            k6bVar = new k6b(o6bVar, o6bVar.getContext());
        }
        return new ub9(k6bVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z = true;
        if (ub9Var.f == 1) {
            k6b k6bVar = (k6b) ub9Var.a;
            if (this.d.u3 != ub9Var.b() - 1) {
                z = false;
            }
            k6bVar.l(z, false);
            k6bVar.j();
        }
    }
}
