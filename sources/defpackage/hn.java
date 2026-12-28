package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hn extends AnimatorListenerAdapter {
    public final byte a;
    public final nn b;

    public hn(nn nnVar, byte b) {
        this.a = b;
        this.b = nnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nn.e(nnVar);
                nn.f();
                return;
            case 1:
                nn.e(nnVar);
                if (nn.a(nnVar) != null) {
                    nn.a(nnVar).run();
                    nn.d(nnVar);
                    return;
                }
                return;
            default:
                nn.b(nnVar);
                return;
        }
    }
}
