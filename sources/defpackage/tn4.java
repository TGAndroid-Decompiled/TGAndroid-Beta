package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class tn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public tn4(thb thbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = thbVar;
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
                un4 un4Var = (un4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                un4Var.b(f, i + 1);
                un4Var.H = 0.0f;
                un4Var.invalidate();
                return;
            case 1:
                thb thbVar = (thb) view;
                thbVar.g0 = f2;
                if (thbVar.getValue() != i) {
                    thbVar.e(thbVar.getValue());
                }
                thbVar.invalidate();
                return;
            default:
                ((pid) view).c(i, f2, false);
                return;
        }
    }

    public tn4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
