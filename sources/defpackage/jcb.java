package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class jcb extends dg9 {
    public int c;
    public final rcb d;

    public jcb(rcb rcbVar) {
        this.d = rcbVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        rcb rcbVar = this.d;
        ocb[] ocbVarArr = rcbVar.h3;
        if (ocbVarArr == null) {
            length = 0;
        } else {
            length = ocbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            qz8 qz8Var = rcbVar.u3;
            if (qz8Var != null) {
                qz8Var.requestLayout();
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
    public final void t(fh9 fh9Var, int i) {
        rcb rcbVar;
        ocb[] ocbVarArr;
        boolean z = true;
        if (fh9Var.f == 1 && (ocbVarArr = (rcbVar = this.d).h3) != null) {
            int i2 = i - 1;
            ocb ocbVar = ocbVarArr[i2];
            final ncb ncbVar = (ncb) fh9Var.a;
            if (rcbVar.v3 != i2) {
                z = false;
            }
            ncbVar.getClass();
            if (!TextUtils.isEmpty(ocbVar.d)) {
                ncbVar.setContentDescription(ocbVar.d);
            } else if (!TextUtils.isEmpty(ocbVar.a)) {
                ncbVar.setContentDescription(ocbVar.a);
            } else {
                ncbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = ncbVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ncbVar.H = null;
            }
            ncbVar.setImageResource(0);
            ncbVar.a();
            final boolean I1 = ncbVar.I.I1();
            ncbVar.x = false;
            ncbVar.E = 1.0f;
            qm.g(glc.t0).b(ocbVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    ncb ncbVar2 = ncb.this;
                    ncbVar2.setOnlyLastFrame(!I1);
                    ncbVar2.g(24, 24, document);
                    ncbVar2.d();
                }
            });
            bm.g3(new y8b(ncbVar, (byte) 5), 60L);
            ncbVar.l(z, false);
            ncbVar.setAlpha(rcbVar.x3);
            ncbVar.setScaleX(rcbVar.x3);
            ncbVar.setScaleY(rcbVar.x3);
            ncbVar.j();
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ncb ncbVar;
        rcb rcbVar = this.d;
        if (i == 0) {
            qz8 qz8Var = new qz8((byte) 11, rcbVar.getContext(), this);
            rcbVar.u3 = qz8Var;
            ncbVar = qz8Var;
        } else {
            ncbVar = new ncb(rcbVar, rcbVar.getContext());
        }
        return new fh9(ncbVar);
    }

    @Override
    public final void y(fh9 fh9Var) {
        boolean z = true;
        if (fh9Var.f == 1) {
            ncb ncbVar = (ncb) fh9Var.a;
            if (this.d.v3 != fh9Var.b() - 1) {
                z = false;
            }
            ncbVar.l(z, false);
            ncbVar.j();
        }
    }
}
