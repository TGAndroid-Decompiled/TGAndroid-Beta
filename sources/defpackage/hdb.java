package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class hdb extends AnimatorListenerAdapter {
    public final byte a;
    public final jdb b;

    public hdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.o0 = false;
                return;
            case 1:
                jdbVar.o0 = false;
                return;
            case 2:
                jdbVar.T.setVisibility(4);
                return;
            case 3:
                jdbVar.D0 = jdbVar.C0;
                jdbVar.d(jdbVar.f0);
                return;
            default:
                jdbVar.E0 = 1.0f;
                FrameLayout frameLayout = jdbVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(jdbVar.E0);
                jdbVar.invalidate();
                return;
        }
    }
}
