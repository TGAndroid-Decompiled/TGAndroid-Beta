package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class ak4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public ak4(u9b u9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = u9bVar;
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
                bk4 bk4Var = (bk4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                bk4Var.b(f, i + 1);
                bk4Var.E = 0.0f;
                bk4Var.invalidate();
                return;
            case 1:
                u9b u9bVar = (u9b) view;
                u9bVar.d0 = f2;
                if (u9bVar.getValue() != i) {
                    u9bVar.e(u9bVar.getValue());
                }
                u9bVar.invalidate();
                return;
            default:
                ((u7d) view).c(i, f2, false);
                return;
        }
    }

    public ak4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
