package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m2a extends AnimatorListenerAdapter {
    public final byte a;
    public final n2a b;

    public m2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                if (n2aVar.h != null) {
                    n2aVar.h = null;
                    n2aVar.e = 0.0f;
                    n2aVar.g();
                    n2aVar.n.e();
                    ao3 ao3Var = n2aVar.a;
                    if (ao3Var != null) {
                        ao3Var.onPause();
                        n2aVar.a.onFragmentDestroy();
                        n2aVar.removeAllViews();
                        n2aVar.a = null;
                        v18.e().k(274, new Object[0]);
                    }
                    n2aVar.d(false);
                    return;
                }
                return;
            default:
                if (n2aVar.h != null) {
                    n2aVar.h = null;
                    n2aVar.d(true);
                    return;
                }
                return;
        }
    }
}
