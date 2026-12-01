package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class l7b extends sb9 {
    public int c;
    public final t7b d;

    public l7b(t7b t7bVar) {
        this.d = t7bVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        t7b t7bVar = this.d;
        q7b[] q7bVarArr = t7bVar.g3;
        if (q7bVarArr == null) {
            length = 0;
        } else {
            length = q7bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            hv8 hv8Var = t7bVar.t3;
            if (hv8Var != null) {
                hv8Var.requestLayout();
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
    public final void t(yc9 yc9Var, int i) {
        t7b t7bVar;
        q7b[] q7bVarArr;
        boolean z = true;
        if (yc9Var.f == 1 && (q7bVarArr = (t7bVar = this.d).g3) != null) {
            int i2 = i - 1;
            q7b q7bVar = q7bVarArr[i2];
            final p7b p7bVar = (p7b) yc9Var.a;
            if (t7bVar.u3 != i2) {
                z = false;
            }
            p7bVar.getClass();
            if (!TextUtils.isEmpty(q7bVar.d)) {
                p7bVar.setContentDescription(q7bVar.d);
            } else if (!TextUtils.isEmpty(q7bVar.a)) {
                p7bVar.setContentDescription(q7bVar.a);
            } else {
                p7bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = p7bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                p7bVar.H = null;
            }
            p7bVar.setImageResource(0);
            p7bVar.a();
            final boolean H1 = p7bVar.I.H1();
            p7bVar.x = false;
            p7bVar.E = 1.0f;
            vl.g(bgc.t0).b(q7bVar.c, new sl() {
                @Override
                public final void a(TLRPC.Document document) {
                    p7b p7bVar2 = p7b.this;
                    p7bVar2.setOnlyLastFrame(!H1);
                    p7bVar2.g(24, 24, document);
                    p7bVar2.d();
                }
            });
            gl.e3(new hoa(p7bVar, (byte) 22), 60L);
            p7bVar.l(z, false);
            p7bVar.setAlpha(t7bVar.w3);
            p7bVar.setScaleX(t7bVar.w3);
            p7bVar.setScaleY(t7bVar.w3);
            p7bVar.j();
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        p7b p7bVar;
        t7b t7bVar = this.d;
        if (i == 0) {
            hv8 hv8Var = new hv8((byte) 11, t7bVar.getContext(), this);
            t7bVar.t3 = hv8Var;
            p7bVar = hv8Var;
        } else {
            p7bVar = new p7b(t7bVar, t7bVar.getContext());
        }
        return new yc9(p7bVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z = true;
        if (yc9Var.f == 1) {
            p7b p7bVar = (p7b) yc9Var.a;
            if (this.d.u3 != yc9Var.b() - 1) {
                z = false;
            }
            p7bVar.l(z, false);
            p7bVar.j();
        }
    }
}
