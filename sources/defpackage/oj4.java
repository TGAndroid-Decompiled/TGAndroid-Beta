package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class oj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public oj4(h8b h8bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = h8bVar;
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
                pj4 pj4Var = (pj4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                pj4Var.b(f, i + 1);
                pj4Var.E = 0.0f;
                pj4Var.invalidate();
                return;
            case 1:
                h8b h8bVar = (h8b) view;
                h8bVar.d0 = f2;
                if (h8bVar.getValue() != i) {
                    h8bVar.e(h8bVar.getValue());
                }
                h8bVar.invalidate();
                return;
            default:
                ((a6d) view).c(i, f2, false);
                return;
        }
    }

    public oj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
