package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class m7b extends tb9 {
    public int c;
    public final u7b d;

    public m7b(u7b u7bVar) {
        this.d = u7bVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        u7b u7bVar = this.d;
        r7b[] r7bVarArr = u7bVar.g3;
        if (r7bVarArr == null) {
            length = 0;
        } else {
            length = r7bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            iv8 iv8Var = u7bVar.t3;
            if (iv8Var != null) {
                iv8Var.requestLayout();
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
    public final void t(zc9 zc9Var, int i) {
        u7b u7bVar;
        r7b[] r7bVarArr;
        boolean z = true;
        if (zc9Var.f == 1 && (r7bVarArr = (u7bVar = this.d).g3) != null) {
            int i2 = i - 1;
            r7b r7bVar = r7bVarArr[i2];
            final q7b q7bVar = (q7b) zc9Var.a;
            if (u7bVar.u3 != i2) {
                z = false;
            }
            q7bVar.getClass();
            if (!TextUtils.isEmpty(r7bVar.d)) {
                q7bVar.setContentDescription(r7bVar.d);
            } else if (!TextUtils.isEmpty(r7bVar.a)) {
                q7bVar.setContentDescription(r7bVar.a);
            } else {
                q7bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = q7bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                q7bVar.H = null;
            }
            q7bVar.setImageResource(0);
            q7bVar.a();
            final boolean H1 = q7bVar.I.H1();
            q7bVar.x = false;
            q7bVar.E = 1.0f;
            vl.g(dgc.t0).b(r7bVar.c, new sl() {
                @Override
                public final void a(TLRPC.Document document) {
                    q7b q7bVar2 = q7b.this;
                    q7bVar2.setOnlyLastFrame(!H1);
                    q7bVar2.g(24, 24, document);
                    q7bVar2.d();
                }
            });
            gl.e3(new ona(q7bVar, (byte) 24), 60L);
            q7bVar.l(z, false);
            q7bVar.setAlpha(u7bVar.w3);
            q7bVar.setScaleX(u7bVar.w3);
            q7bVar.setScaleY(u7bVar.w3);
            q7bVar.j();
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        q7b q7bVar;
        u7b u7bVar = this.d;
        if (i == 0) {
            iv8 iv8Var = new iv8((byte) 11, u7bVar.getContext(), this);
            u7bVar.t3 = iv8Var;
            q7bVar = iv8Var;
        } else {
            q7bVar = new q7b(u7bVar, u7bVar.getContext());
        }
        return new zc9(q7bVar);
    }

    @Override
    public final void y(zc9 zc9Var) {
        boolean z = true;
        if (zc9Var.f == 1) {
            q7b q7bVar = (q7b) zc9Var.a;
            if (this.d.u3 != zc9Var.b() - 1) {
                z = false;
            }
            q7bVar.l(z, false);
            q7bVar.j();
        }
    }
}
