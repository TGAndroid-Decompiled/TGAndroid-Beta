package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ci4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public ci4(a5b a5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = a5bVar;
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
                di4 di4Var = (di4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                di4Var.b(f, i + 1);
                di4Var.E = 0.0f;
                di4Var.invalidate();
                return;
            case 1:
                a5b a5bVar = (a5b) view;
                a5bVar.d0 = f2;
                if (a5bVar.getValue() != i) {
                    a5bVar.e(a5bVar.getValue());
                }
                a5bVar.invalidate();
                return;
            default:
                ((v2d) view).c(i, f2, false);
                return;
        }
    }

    public ci4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
