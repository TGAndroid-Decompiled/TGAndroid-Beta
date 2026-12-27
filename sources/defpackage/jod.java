package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jod extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final lod c;

    public jod(lod lodVar, int i, byte b) {
        this.a = b;
        this.c = lodVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        lod lodVar = this.c;
        switch (b) {
            case 0:
                lodVar.r = 0;
                lodVar.setBackgroundColor(i);
                lodVar.invalidate();
                return;
            default:
                lodVar.setBackgroundColor(i);
                lodVar.r = 0;
                lodVar.invalidate();
                return;
        }
    }
}
