package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class hj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public hj4(h7b h7bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = h7bVar;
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
                ij4 ij4Var = (ij4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ij4Var.b(f, i + 1);
                ij4Var.E = 0.0f;
                ij4Var.invalidate();
                return;
            case 1:
                h7b h7bVar = (h7b) view;
                h7bVar.d0 = f2;
                if (h7bVar.getValue() != i) {
                    h7bVar.e(h7bVar.getValue());
                }
                h7bVar.invalidate();
                return;
            default:
                ((k5d) view).c(i, f2, false);
                return;
        }
    }

    public hj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
