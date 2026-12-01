package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class di4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public di4(z4b z4bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = z4bVar;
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
                ei4 ei4Var = (ei4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ei4Var.b(f, i + 1);
                ei4Var.E = 0.0f;
                ei4Var.invalidate();
                return;
            case 1:
                z4b z4bVar = (z4b) view;
                z4bVar.d0 = f2;
                if (z4bVar.getValue() != i) {
                    z4bVar.e(z4bVar.getValue());
                }
                z4bVar.invalidate();
                return;
            default:
                ((u2d) view).c(i, f2, false);
                return;
        }
    }

    public di4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
