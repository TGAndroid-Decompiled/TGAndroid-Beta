package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iq9 extends AnimatorListenerAdapter {
    public final byte a;
    public final jq9 b;

    public iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                if (jq9Var.h != null) {
                    jq9Var.h = null;
                    jq9Var.e = 0.0f;
                    jq9Var.g();
                    jq9Var.n.e();
                    lk3 lk3Var = jq9Var.a;
                    if (lk3Var != null) {
                        lk3Var.onPause();
                        jq9Var.a.onFragmentDestroy();
                        jq9Var.removeAllViews();
                        jq9Var.a = null;
                        ws7.e().k(278, new Object[0]);
                    }
                    jq9Var.d(false);
                    return;
                }
                return;
            default:
                if (jq9Var.h != null) {
                    jq9Var.h = null;
                    jq9Var.d(true);
                    return;
                }
                return;
        }
    }
}
