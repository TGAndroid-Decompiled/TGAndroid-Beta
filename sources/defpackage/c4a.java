package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c4a extends AnimatorListenerAdapter {
    public final byte a;
    public final d4a b;

    public c4a(d4a d4aVar, byte b) {
        this.a = b;
        this.b = d4aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d4a d4aVar = this.b;
        switch (b) {
            case 0:
                if (d4aVar.h != null) {
                    d4aVar.h = null;
                    d4aVar.e = 0.0f;
                    d4aVar.g();
                    d4aVar.n.e();
                    fp3 fp3Var = d4aVar.a;
                    if (fp3Var != null) {
                        fp3Var.onPause();
                        d4aVar.a.onFragmentDestroy();
                        d4aVar.removeAllViews();
                        d4aVar.a = null;
                        j38.e().k(278, new Object[0]);
                    }
                    d4aVar.d(false);
                    return;
                }
                return;
            default:
                if (d4aVar.h != null) {
                    d4aVar.h = null;
                    d4aVar.d(true);
                    return;
                }
                return;
        }
    }
}
