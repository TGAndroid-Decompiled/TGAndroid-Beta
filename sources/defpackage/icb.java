package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class icb extends cg9 {
    public int c;
    public final qcb d;

    public icb(qcb qcbVar) {
        this.d = qcbVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        qcb qcbVar = this.d;
        ncb[] ncbVarArr = qcbVar.h3;
        if (ncbVarArr == null) {
            length = 0;
        } else {
            length = ncbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            pz8 pz8Var = qcbVar.u3;
            if (pz8Var != null) {
                pz8Var.requestLayout();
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
    public final void t(eh9 eh9Var, int i) {
        qcb qcbVar;
        ncb[] ncbVarArr;
        boolean z = true;
        if (eh9Var.f == 1 && (ncbVarArr = (qcbVar = this.d).h3) != null) {
            int i2 = i - 1;
            ncb ncbVar = ncbVarArr[i2];
            final mcb mcbVar = (mcb) eh9Var.a;
            if (qcbVar.v3 != i2) {
                z = false;
            }
            mcbVar.getClass();
            if (!TextUtils.isEmpty(ncbVar.d)) {
                mcbVar.setContentDescription(ncbVar.d);
            } else if (!TextUtils.isEmpty(ncbVar.a)) {
                mcbVar.setContentDescription(ncbVar.a);
            } else {
                mcbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = mcbVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                mcbVar.H = null;
            }
            mcbVar.setImageResource(0);
            mcbVar.a();
            final boolean I1 = mcbVar.I.I1();
            mcbVar.x = false;
            mcbVar.E = 1.0f;
            qm.g(dlc.t0).b(ncbVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    mcb mcbVar2 = mcb.this;
                    mcbVar2.setOnlyLastFrame(!I1);
                    mcbVar2.g(24, 24, document);
                    mcbVar2.d();
                }
            });
            bm.g3(new x8b(mcbVar, (byte) 5), 60L);
            mcbVar.l(z, false);
            mcbVar.setAlpha(qcbVar.x3);
            mcbVar.setScaleX(qcbVar.x3);
            mcbVar.setScaleY(qcbVar.x3);
            mcbVar.j();
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        mcb mcbVar;
        qcb qcbVar = this.d;
        if (i == 0) {
            pz8 pz8Var = new pz8((byte) 11, qcbVar.getContext(), this);
            qcbVar.u3 = pz8Var;
            mcbVar = pz8Var;
        } else {
            mcbVar = new mcb(qcbVar, qcbVar.getContext());
        }
        return new eh9(mcbVar);
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z = true;
        if (eh9Var.f == 1) {
            mcb mcbVar = (mcb) eh9Var.a;
            if (this.d.v3 != eh9Var.b() - 1) {
                z = false;
            }
            mcbVar.l(z, false);
            mcbVar.j();
        }
    }
}
