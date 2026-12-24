package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class amb extends to9 {
    public int c;
    public final imb d;

    public amb(imb imbVar) {
        this.d = imbVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        imb imbVar = this.d;
        fmb[] fmbVarArr = imbVar.j3;
        if (fmbVarArr == null) {
            length = 0;
        } else {
            length = fmbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            x79 x79Var = imbVar.w3;
            if (x79Var != null) {
                x79Var.requestLayout();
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
    public final void t(vp9 vp9Var, int i) {
        imb imbVar;
        fmb[] fmbVarArr;
        boolean z = true;
        if (vp9Var.f == 1 && (fmbVarArr = (imbVar = this.d).j3) != null) {
            int i2 = i - 1;
            fmb fmbVar = fmbVarArr[i2];
            final emb embVar = (emb) vp9Var.a;
            if (imbVar.x3 != i2) {
                z = false;
            }
            embVar.getClass();
            if (!TextUtils.isEmpty(fmbVar.d)) {
                embVar.setContentDescription(fmbVar.d);
            } else if (!TextUtils.isEmpty(fmbVar.a)) {
                embVar.setContentDescription(fmbVar.a);
            } else {
                embVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = embVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                embVar.K = null;
            }
            embVar.setImageResource(0);
            embVar.a();
            final boolean J1 = embVar.L.J1();
            embVar.x = false;
            embVar.H = 1.0f;
            rn.g(hwc.w0).b(fmbVar.c, new on() {
                @Override
                public final void a(TLRPC.Document document) {
                    emb embVar2 = emb.this;
                    embVar2.setOnlyLastFrame(!J1);
                    embVar2.g(24, 24, document);
                    embVar2.d();
                }
            });
            cn.h3(new adb(embVar, (byte) 14), 60L);
            embVar.l(z, false);
            embVar.setAlpha(imbVar.z3);
            embVar.setScaleX(imbVar.z3);
            embVar.setScaleY(imbVar.z3);
            embVar.j();
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        emb embVar;
        imb imbVar = this.d;
        if (i == 0) {
            x79 x79Var = new x79((byte) 11, imbVar.getContext(), this);
            imbVar.w3 = x79Var;
            embVar = x79Var;
        } else {
            embVar = new emb(imbVar, imbVar.getContext());
        }
        return new vp9(embVar);
    }

    @Override
    public final void y(vp9 vp9Var) {
        boolean z = true;
        if (vp9Var.f == 1) {
            emb embVar = (emb) vp9Var.a;
            if (this.d.x3 != vp9Var.b() - 1) {
                z = false;
            }
            embVar.l(z, false);
            embVar.j();
        }
    }
}
