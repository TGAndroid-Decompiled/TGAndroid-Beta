package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class kj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public kj4(q7b q7bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = q7bVar;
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
                lj4 lj4Var = (lj4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                lj4Var.b(f, i + 1);
                lj4Var.E = 0.0f;
                lj4Var.invalidate();
                return;
            case 1:
                q7b q7bVar = (q7b) view;
                q7bVar.d0 = f2;
                if (q7bVar.getValue() != i) {
                    q7bVar.e(q7bVar.getValue());
                }
                q7bVar.invalidate();
                return;
            default:
                ((r5d) view).c(i, f2, false);
                return;
        }
    }

    public kj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
