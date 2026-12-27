package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v3a extends AnimatorListenerAdapter {
    public final byte a;
    public final w3a b;

    public v3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                if (w3aVar.h != null) {
                    w3aVar.h = null;
                    w3aVar.e = 0.0f;
                    w3aVar.g();
                    w3aVar.n.e();
                    yo3 yo3Var = w3aVar.a;
                    if (yo3Var != null) {
                        yo3Var.onPause();
                        w3aVar.a.onFragmentDestroy();
                        w3aVar.removeAllViews();
                        w3aVar.a = null;
                        e38.e().k(278, new Object[0]);
                    }
                    w3aVar.d(false);
                    return;
                }
                return;
            default:
                if (w3aVar.h != null) {
                    w3aVar.h = null;
                    w3aVar.d(true);
                    return;
                }
                return;
        }
    }
}
