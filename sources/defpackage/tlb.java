package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class tlb extends no9 {
    public int c;
    public final bmb d;

    public tlb(bmb bmbVar) {
        this.d = bmbVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        bmb bmbVar = this.d;
        ylb[] ylbVarArr = bmbVar.j3;
        if (ylbVarArr == null) {
            length = 0;
        } else {
            length = ylbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            u79 u79Var = bmbVar.w3;
            if (u79Var != null) {
                u79Var.requestLayout();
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
    public final void t(pp9 pp9Var, int i) {
        bmb bmbVar;
        ylb[] ylbVarArr;
        boolean z = true;
        if (pp9Var.f == 1 && (ylbVarArr = (bmbVar = this.d).j3) != null) {
            int i2 = i - 1;
            ylb ylbVar = ylbVarArr[i2];
            final xlb xlbVar = (xlb) pp9Var.a;
            if (bmbVar.x3 != i2) {
                z = false;
            }
            xlbVar.getClass();
            if (!TextUtils.isEmpty(ylbVar.d)) {
                xlbVar.setContentDescription(ylbVar.d);
            } else if (!TextUtils.isEmpty(ylbVar.a)) {
                xlbVar.setContentDescription(ylbVar.a);
            } else {
                xlbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = xlbVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                xlbVar.K = null;
            }
            xlbVar.setImageResource(0);
            xlbVar.a();
            final boolean K1 = xlbVar.L.K1();
            xlbVar.x = false;
            xlbVar.H = 1.0f;
            pn.g(mfe.w0).b(ylbVar.c, new mn() {
                @Override
                public final void a(TLRPC.Document document) {
                    xlb xlbVar2 = xlb.this;
                    xlbVar2.setOnlyLastFrame(!K1);
                    xlbVar2.g(24, 24, document);
                    xlbVar2.d();
                }
            });
            an.i3(new tcb(xlbVar, (byte) 14), 60L);
            xlbVar.l(z, false);
            xlbVar.setAlpha(bmbVar.z3);
            xlbVar.setScaleX(bmbVar.z3);
            xlbVar.setScaleY(bmbVar.z3);
            xlbVar.j();
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        xlb xlbVar;
        bmb bmbVar = this.d;
        if (i == 0) {
            u79 u79Var = new u79((byte) 11, bmbVar.getContext(), this);
            bmbVar.w3 = u79Var;
            xlbVar = u79Var;
        } else {
            xlbVar = new xlb(bmbVar, bmbVar.getContext());
        }
        return new pp9(xlbVar);
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z = true;
        if (pp9Var.f == 1) {
            xlb xlbVar = (xlb) pp9Var.a;
            if (this.d.x3 != pp9Var.b() - 1) {
                z = false;
            }
            xlbVar.l(z, false);
            xlbVar.j();
        }
    }
}
