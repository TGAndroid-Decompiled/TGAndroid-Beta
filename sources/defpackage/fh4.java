package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class fh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public fh4(v3b v3bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = v3bVar;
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
                gh4 gh4Var = (gh4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                gh4Var.b(f, i + 1);
                gh4Var.E = 0.0f;
                gh4Var.invalidate();
                return;
            case 1:
                v3b v3bVar = (v3b) view;
                v3bVar.d0 = f2;
                if (v3bVar.getValue() != i) {
                    v3bVar.e(v3bVar.getValue());
                }
                v3bVar.invalidate();
                return;
            default:
                ((r1d) view).c(i, f2, false);
                return;
        }
    }

    public fh4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
