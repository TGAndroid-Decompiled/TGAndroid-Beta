package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b3a extends AnimatorListenerAdapter {
    public final byte a;
    public final c3a b;

    public b3a(c3a c3aVar, byte b) {
        this.a = b;
        this.b = c3aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c3a c3aVar = this.b;
        switch (b) {
            case 0:
                if (c3aVar.h != null) {
                    c3aVar.h = null;
                    c3aVar.e = 0.0f;
                    c3aVar.g();
                    c3aVar.n.e();
                    dp3 dp3Var = c3aVar.a;
                    if (dp3Var != null) {
                        dp3Var.onPause();
                        c3aVar.a.onFragmentDestroy();
                        c3aVar.removeAllViews();
                        c3aVar.a = null;
                        v28.e().k(278, new Object[0]);
                    }
                    c3aVar.d(false);
                    return;
                }
                return;
            default:
                if (c3aVar.h != null) {
                    c3aVar.h = null;
                    c3aVar.d(true);
                    return;
                }
                return;
        }
    }
}
