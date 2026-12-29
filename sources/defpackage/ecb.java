package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class ecb extends bh9 {
    public int c;
    public final mcb d;

    public ecb(mcb mcbVar) {
        this.d = mcbVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        mcb mcbVar = this.d;
        jcb[] jcbVarArr = mcbVar.j3;
        if (jcbVarArr == null) {
            length = 0;
        } else {
            length = jcbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            vv8 vv8Var = mcbVar.w3;
            if (vv8Var != null) {
                vv8Var.requestLayout();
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
    public final void t(ci9 ci9Var, int i) {
        mcb mcbVar;
        jcb[] jcbVarArr;
        boolean z = true;
        if (ci9Var.f == 1 && (jcbVarArr = (mcbVar = this.d).j3) != null) {
            int i2 = i - 1;
            jcb jcbVar = jcbVarArr[i2];
            final icb icbVar = (icb) ci9Var.a;
            if (mcbVar.x3 != i2) {
                z = false;
            }
            icbVar.getClass();
            if (!TextUtils.isEmpty(jcbVar.d)) {
                icbVar.setContentDescription(jcbVar.d);
            } else if (!TextUtils.isEmpty(jcbVar.a)) {
                icbVar.setContentDescription(jcbVar.a);
            } else {
                icbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = icbVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                icbVar.K = null;
            }
            icbVar.setImageResource(0);
            icbVar.a();
            final boolean K1 = icbVar.L.K1();
            icbVar.x = false;
            icbVar.H = 1.0f;
            cn.g(t9f.w0).b(jcbVar.c, new zm() {
                @Override
                public final void a(TLRPC.Document document) {
                    icb icbVar2 = icb.this;
                    icbVar2.setOnlyLastFrame(!K1);
                    icbVar2.g(24, 24, document);
                    icbVar2.d();
                }
            });
            nm.i3(new qwa(icbVar, (byte) 19), 60L);
            icbVar.l(z, false);
            icbVar.setAlpha(mcbVar.z3);
            icbVar.setScaleX(mcbVar.z3);
            icbVar.setScaleY(mcbVar.z3);
            icbVar.j();
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        icb icbVar;
        mcb mcbVar = this.d;
        if (i == 0) {
            vv8 vv8Var = new vv8((byte) 12, mcbVar.getContext(), this);
            mcbVar.w3 = vv8Var;
            icbVar = vv8Var;
        } else {
            icbVar = new icb(mcbVar, mcbVar.getContext());
        }
        return new ci9(icbVar);
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean z = true;
        if (ci9Var.f == 1) {
            icb icbVar = (icb) ci9Var.a;
            if (this.d.x3 != ci9Var.b() - 1) {
                z = false;
            }
            icbVar.l(z, false);
            icbVar.j();
        }
    }
}
