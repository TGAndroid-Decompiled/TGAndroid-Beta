package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class hh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public hh4(v2b v2bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = v2bVar;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        float f2 = this.b;
        int i = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                ih4 ih4Var = (ih4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ih4Var.b(f, i + 1);
                ih4Var.E = 0.0f;
                ih4Var.invalidate();
                return;
            case 1:
                v2b v2bVar = (v2b) view;
                v2bVar.d0 = f2;
                if (v2bVar.getValue() != i) {
                    v2bVar.e(v2bVar.getValue());
                }
                v2bVar.invalidate();
                return;
            default:
                ((l0d) view).c(i, f2, false);
                return;
        }
    }

    public hh4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
