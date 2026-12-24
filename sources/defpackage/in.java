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
                    j19.u(((dq6) ((ge0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), m93.k, 250L);
                }
                return super.g0(drawable, str, i, z, i2);
            case 4:
                jn8 jn8Var = (jn8) obj;
                boolean g03 = super.g0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = jn8Var.M0) != null) {
                    runnable.run();
                    jn8Var.M0 = null;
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
                View view = ((fc2) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 6:
                super.invalidate();
                mgd mgdVar = ((lgd) obj).d0;
                int i = mgd.M1;
                mgdVar.h0();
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
