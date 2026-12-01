package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class vh4 implements jb9, kb9 {
    public final fi4 a;

    public vh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        fi4 fi4Var = this.a;
        if (fi4Var.K.b() && !fi4Var.n && fi4Var.K.k((di4) view)) {
            fi4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ai4 ai4Var;
        fi4 fi4Var = this.a;
        if (fi4Var.K.b()) {
            di4 di4Var = (di4) view;
            if (fi4Var.n) {
                if (i != 0) {
                    int M = gl.M(6.0f);
                    RectF rectF = di4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        fi4Var.K.r(di4Var.b.a);
                    }
                }
            } else if (i == fi4Var.L && (ai4Var = fi4Var.K) != null) {
                ai4Var.e();
            } else {
                fi4Var.i(di4Var.b, i);
            }
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
