package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class in extends ImageReceiver {
    public final byte Q1;
    public final Object R1;

    public in(Object obj, byte b) {
        super(null);
        this.Q1 = b;
        this.R1 = obj;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                rn rnVar = (rn) obj;
                rnVar.j();
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (rnVar.m && B()) {
                    rnVar.m = false;
                    cn.g3(new b1(rnVar, (byte) 17));
                }
                return g0;
            case 1:
                boolean g02 = super.g0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 21));
                duration.start();
                return g02;
            case 2:
            default:
                return super.g0(drawable, str, i, z, i2);
            case 3:
                if (drawable != null && i != 1) {
                    k09.u(((aq6) ((ge0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), k93.k, 250L);
                }
                return super.g0(drawable, str, i, z, i2);
            case 4:
                jm8 jm8Var = (jm8) obj;
                boolean g03 = super.g0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = jm8Var.M0) != null) {
                    runnable.run();
                    jm8Var.M0 = null;
                }
                return g03;
            case 5:
                boolean g04 = super.g0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                return g04;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((rn) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((dc2) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 6:
                super.invalidate();
                dfd dfdVar = ((cfd) obj).d0;
                int i = dfd.M1;
                dfdVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    public in(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}
