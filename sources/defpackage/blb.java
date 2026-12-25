package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class blb extends tn9 {
    public int c;
    public final jlb d;

    public blb(jlb jlbVar) {
        this.d = jlbVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        jlb jlbVar = this.d;
        glb[] glbVarArr = jlbVar.j3;
        if (glbVarArr == null) {
            length = 0;
        } else {
            length = glbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            a79 a79Var = jlbVar.w3;
            if (a79Var != null) {
                a79Var.requestLayout();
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
    public final void t(vo9 vo9Var, int i) {
        jlb jlbVar;
        glb[] glbVarArr;
        boolean z = true;
        if (vo9Var.f == 1 && (glbVarArr = (jlbVar = this.d).j3) != null) {
            int i2 = i - 1;
            glb glbVar = glbVarArr[i2];
            final flb flbVar = (flb) vo9Var.a;
            if (jlbVar.x3 != i2) {
                z = false;
            }
            flbVar.getClass();
            if (!TextUtils.isEmpty(glbVar.d)) {
                flbVar.setContentDescription(glbVar.d);
            } else if (!TextUtils.isEmpty(glbVar.a)) {
                flbVar.setContentDescription(glbVar.a);
            } else {
                flbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = flbVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                flbVar.K = null;
            }
            flbVar.setImageResource(0);
            flbVar.a();
            final boolean K1 = flbVar.L.K1();
            flbVar.x = false;
            flbVar.H = 1.0f;
            rn.g(yuc.w0).b(glbVar.c, new on() {
                @Override
                public final void a(TLRPC.Document document) {
                    flb flbVar2 = flb.this;
                    flbVar2.setOnlyLastFrame(!K1);
                    flbVar2.g(24, 24, document);
                    flbVar2.d();
                }
            });
            cn.h3(new gab(flbVar, (byte) 16), 60L);
            flbVar.l(z, false);
            flbVar.setAlpha(jlbVar.z3);
            flbVar.setScaleX(jlbVar.z3);
            flbVar.setScaleY(jlbVar.z3);
            flbVar.j();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        flb flbVar;
        jlb jlbVar = this.d;
        if (i == 0) {
            a79 a79Var = new a79((byte) 11, jlbVar.getContext(), this);
            jlbVar.w3 = a79Var;
            flbVar = a79Var;
        } else {
            flbVar = new flb(jlbVar, jlbVar.getContext());
        }
        return new vo9(flbVar);
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z = true;
        if (vo9Var.f == 1) {
            flb flbVar = (flb) vo9Var.a;
            if (this.d.x3 != vo9Var.b() - 1) {
                z = false;
            }
            flbVar.l(z, false);
            flbVar.j();
        }
    }
}
