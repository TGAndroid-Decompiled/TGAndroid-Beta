package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class fcb extends zf9 {
    public int c;
    public final ncb d;

    public fcb(ncb ncbVar) {
        this.d = ncbVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        ncb ncbVar = this.d;
        kcb[] kcbVarArr = ncbVar.h3;
        if (kcbVarArr == null) {
            length = 0;
        } else {
            length = kcbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            lz8 lz8Var = ncbVar.u3;
            if (lz8Var != null) {
                lz8Var.requestLayout();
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
    public final void t(bh9 bh9Var, int i) {
        ncb ncbVar;
        kcb[] kcbVarArr;
        boolean z = true;
        if (bh9Var.f == 1 && (kcbVarArr = (ncbVar = this.d).h3) != null) {
            int i2 = i - 1;
            kcb kcbVar = kcbVarArr[i2];
            final jcb jcbVar = (jcb) bh9Var.a;
            if (ncbVar.v3 != i2) {
                z = false;
            }
            jcbVar.getClass();
            if (!TextUtils.isEmpty(kcbVar.d)) {
                jcbVar.setContentDescription(kcbVar.d);
            } else if (!TextUtils.isEmpty(kcbVar.a)) {
                jcbVar.setContentDescription(kcbVar.a);
            } else {
                jcbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = jcbVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                jcbVar.H = null;
            }
            jcbVar.setImageResource(0);
            jcbVar.a();
            final boolean I1 = jcbVar.I.I1();
            jcbVar.x = false;
            jcbVar.E = 1.0f;
            qm.g(wkc.t0).b(kcbVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    jcb jcbVar2 = jcb.this;
                    jcbVar2.setOnlyLastFrame(!I1);
                    jcbVar2.g(24, 24, document);
                    jcbVar2.d();
                }
            });
            bm.g3(new u8b(jcbVar, (byte) 5), 60L);
            jcbVar.l(z, false);
            jcbVar.setAlpha(ncbVar.x3);
            jcbVar.setScaleX(ncbVar.x3);
            jcbVar.setScaleY(ncbVar.x3);
            jcbVar.j();
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        jcb jcbVar;
        ncb ncbVar = this.d;
        if (i == 0) {
            lz8 lz8Var = new lz8((byte) 11, ncbVar.getContext(), this);
            ncbVar.u3 = lz8Var;
            jcbVar = lz8Var;
        } else {
            jcbVar = new jcb(ncbVar, ncbVar.getContext());
        }
        return new bh9(jcbVar);
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z = true;
        if (bh9Var.f == 1) {
            jcb jcbVar = (jcb) bh9Var.a;
            if (this.d.v3 != bh9Var.b() - 1) {
                z = false;
            }
            jcbVar.l(z, false);
            jcbVar.j();
        }
    }
}
