package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class dk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public dk4(aab aabVar, float f, int i) {
        this.a = (byte) 1;
        this.d = aabVar;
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
                aab aabVar = (aab) view;
                aabVar.d0 = f2;
                if (aabVar.getValue() != i) {
                    aabVar.e(aabVar.getValue());
                }
                aabVar.invalidate();
                return;
            default:
                ((i8d) view).c(i, f2, false);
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
