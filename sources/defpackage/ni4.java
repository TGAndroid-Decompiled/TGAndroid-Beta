package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ni4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public ni4(b3b b3bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = b3bVar;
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
                oi4 oi4Var = (oi4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                oi4Var.b(f, i + 1);
                oi4Var.H = 0.0f;
                oi4Var.invalidate();
                return;
            case 1:
                b3b b3bVar = (b3b) view;
                b3bVar.g0 = f2;
                if (b3bVar.getValue() != i) {
                    b3bVar.e(b3bVar.getValue());
                }
                b3bVar.invalidate();
                return;
            default:
                ((j6g) view).c(i, f2, false);
                return;
        }
    }

    public ni4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
