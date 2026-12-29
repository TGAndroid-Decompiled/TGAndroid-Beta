package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class tm extends ImageReceiver {
    public final byte Q1;
    public final Object R1;

    public tm(Object obj, byte b) {
        super(null);
        this.Q1 = b;
        this.R1 = obj;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                cn cnVar = (cn) obj;
                cnVar.j();
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (cnVar.m && B()) {
                    cnVar.m = false;
                    nm.h3(new b1(cnVar, (byte) 17));
                }
                return f0;
            case 1:
                boolean f02 = super.f0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 21));
                duration.start();
                return f02;
            case 2:
            default:
                return super.f0(drawable, str, i, z, i2);
            case 3:
                if (drawable != null && i != 1) {
                    nu8.u(((kk6) ((od0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), i63.k, 250L);
                }
                return super.f0(drawable, str, i, z, i2);
            case 4:
                tg8 tg8Var = (tg8) obj;
                boolean f03 = super.f0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = tg8Var.M0) != null) {
                    runnable.run();
                    tg8Var.M0 = null;
                }
                return f03;
            case 5:
                boolean f04 = super.f0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                return f04;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((cn) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((w92) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 6:
                super.invalidate();
                auf aufVar = ((ztf) obj).d0;
                int i = auf.M1;
                aufVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    public tm(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}
