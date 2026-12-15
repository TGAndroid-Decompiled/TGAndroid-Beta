package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class dk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public dk4(y9b y9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = y9bVar;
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
                ek4 ek4Var = (ek4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ek4Var.b(f, i + 1);
                ek4Var.E = 0.0f;
                ek4Var.invalidate();
                return;
            case 1:
                y9b y9bVar = (y9b) view;
                y9bVar.d0 = f2;
                if (y9bVar.getValue() != i) {
                    y9bVar.e(y9bVar.getValue());
                }
                y9bVar.invalidate();
                return;
            default:
                ((g8d) view).c(i, f2, false);
                return;
        }
    }

    public dk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
