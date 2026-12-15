package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final kv9 b;

    public jv9(kv9 kv9Var, byte b) {
        this.a = b;
        this.b = kv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kv9 kv9Var = this.b;
        switch (b) {
            case 0:
                if (kv9Var.h != null) {
                    kv9Var.h = null;
                    kv9Var.e = 0.0f;
                    kv9Var.g();
                    kv9Var.n.e();
                    ml3 ml3Var = kv9Var.a;
                    if (ml3Var != null) {
                        ml3Var.onPause();
                        kv9Var.a.onFragmentDestroy();
                        kv9Var.removeAllViews();
                        kv9Var.a = null;
                        ov7.e().k(274, new Object[0]);
                    }
                    kv9Var.d(false);
                    return;
                }
                return;
            default:
                if (kv9Var.h != null) {
                    kv9Var.h = null;
                    kv9Var.d(true);
                    return;
                }
                return;
        }
    }
}
