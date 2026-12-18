package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class n8c extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final f9c e;

    public n8c(f9c f9cVar, boolean z, int i, int i2, boolean z2) {
        this.e = f9cVar;
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = z2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        f9c f9cVar = this.e;
        f9cVar.w1 = null;
        FrameLayout[] frameLayoutArr = f9cVar.Q0;
        int i = this.c;
        boolean z = this.b;
        if (this.a) {
            if (frameLayoutArr[z ? 1 : 0].getVisibility() == 0) {
                frameLayoutArr[z ? 1 : 0].setAlpha(1.0f);
                frameLayoutArr[z ? 1 : 0].setVisibility(4);
            }
        } else {
            frameLayoutArr[i].setVisibility(4);
        }
        byte b = f9cVar.b;
        char c = 2;
        if (b != 1 && b != 2) {
            if (i == 1) {
                frameLayoutArr[z ? 1 : 0].setAlpha(0.0f);
                return;
            }
            return;
        }
        ogd[] ogdVarArr = f9cVar.O0;
        if (this.d) {
            c = 0;
        }
        ogdVarArr[c].setVisibility(4);
    }
}
