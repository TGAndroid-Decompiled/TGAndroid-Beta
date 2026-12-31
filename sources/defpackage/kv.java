package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.l;
public final class kv extends AnimatorListenerAdapter {
    public final byte a;
    public final l b;

    public kv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                pm.h3(new b1(this, (byte) 23));
                return;
            default:
                l lVar = this.b;
                Runnable runnable = lVar.e0;
                if (runnable != null) {
                    runnable.run();
                    lVar.e0 = null;
                    return;
                }
                return;
        }
    }
}
