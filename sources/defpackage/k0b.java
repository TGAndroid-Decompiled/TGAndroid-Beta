package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class k0b extends AnimatorListenerAdapter {
    public final byte a;
    public final m0b b;

    public k0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.k0 = false;
                return;
            case 1:
                m0bVar.k0 = false;
                return;
            case 2:
                m0bVar.P.setVisibility(4);
                return;
            case 3:
                m0bVar.z0 = m0bVar.y0;
                m0bVar.d(m0bVar.b0);
                return;
            default:
                m0bVar.A0 = 1.0f;
                FrameLayout frameLayout = m0bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(m0bVar.A0);
                m0bVar.invalidate();
                return;
        }
    }
}
