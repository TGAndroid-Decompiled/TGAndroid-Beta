package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class m4b extends AnimatorListenerAdapter {
    public final byte a;
    public final p4b b;

    public m4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.l0 = false;
                return;
            case 1:
                p4bVar.l0 = false;
                return;
            case 2:
                p4bVar.Q.setVisibility(4);
                return;
            case 3:
                p4bVar.A0 = p4bVar.z0;
                p4bVar.d(p4bVar.c0);
                return;
            default:
                p4bVar.B0 = 1.0f;
                FrameLayout frameLayout = p4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(p4bVar.B0);
                p4bVar.invalidate();
                return;
        }
    }
}
