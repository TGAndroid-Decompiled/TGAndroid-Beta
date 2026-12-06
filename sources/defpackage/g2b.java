package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class g2b extends AnimatorListenerAdapter {
    public final byte a;
    public final i2b b;

    public g2b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.k0 = false;
                return;
            case 1:
                i2bVar.k0 = false;
                return;
            case 2:
                i2bVar.P.setVisibility(4);
                return;
            case 3:
                i2bVar.z0 = i2bVar.y0;
                i2bVar.d(i2bVar.b0);
                return;
            default:
                i2bVar.A0 = 1.0f;
                FrameLayout frameLayout = i2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(i2bVar.A0);
                i2bVar.invalidate();
                return;
        }
    }
}
