package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d3c extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final f3c c;

    public d3c(f3c f3cVar, int i, byte b) {
        this.a = b;
        this.c = f3cVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        f3c f3cVar = this.c;
        switch (b) {
            case 0:
                f3cVar.r = 0;
                f3cVar.setBackgroundColor(i);
                f3cVar.invalidate();
                return;
            default:
                f3cVar.setBackgroundColor(i);
                f3cVar.r = 0;
                f3cVar.invalidate();
                return;
        }
    }
}
