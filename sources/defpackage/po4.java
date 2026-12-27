package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class po4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public po4(kjb kjbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = kjbVar;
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
                qo4 qo4Var = (qo4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                qo4Var.b(f, i + 1);
                qo4Var.H = 0.0f;
                qo4Var.invalidate();
                return;
            case 1:
                kjb kjbVar = (kjb) view;
                kjbVar.g0 = f2;
                if (kjbVar.getValue() != i) {
                    kjbVar.e(kjbVar.getValue());
                }
                kjbVar.invalidate();
                return;
            default:
                ((l4f) view).c(i, f2, false);
                return;
        }
    }

    public po4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
