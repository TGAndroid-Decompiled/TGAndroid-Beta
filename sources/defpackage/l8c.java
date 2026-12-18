package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l8c extends AnimatorListenerAdapter {
    public final f9c a;

    public l8c(f9c f9cVar) {
        this.a = f9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        f9c f9cVar = this.a;
        ogd[] ogdVarArr = f9cVar.O0;
        if (f9cVar.b1 != null) {
            c = 0;
        } else {
            c = 2;
        }
        ogdVarArr[c].setVisibility(4);
    }
}
