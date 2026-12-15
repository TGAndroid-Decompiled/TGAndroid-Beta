package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ck4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public ck4(x9b x9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = x9bVar;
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
                dk4 dk4Var = (dk4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                dk4Var.b(f, i + 1);
                dk4Var.E = 0.0f;
                dk4Var.invalidate();
                return;
            case 1:
                x9b x9bVar = (x9b) view;
                x9bVar.d0 = f2;
                if (x9bVar.getValue() != i) {
                    x9bVar.e(x9bVar.getValue());
                }
                x9bVar.invalidate();
                return;
            default:
                ((e8d) view).c(i, f2, false);
                return;
        }
    }

    public ck4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
