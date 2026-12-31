package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class vm extends ImageReceiver {
    public final byte Q1;
    public final Object R1;

    public vm(Object obj, byte b) {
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
                en enVar = (en) obj;
                enVar.j();
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (enVar.m && B()) {
                    enVar.m = false;
                    pm.h3(new b1(enVar, (byte) 17));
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
                    qp8.u(((ug6) ((jd0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), t43.k, 250L);
                }
                return super.f0(drawable, str, i, z, i2);
            case 4:
                xb8 xb8Var = (xb8) obj;
                boolean f03 = super.f0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = xb8Var.M0) != null) {
                    runnable.run();
                    xb8Var.M0 = null;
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
                ((en) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((p82) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 6:
                ((qkf) obj).invalidate();
                return;
            case 7:
                super.invalidate();
                y1g y1gVar = ((x1g) obj).d0;
                int i = y1g.M1;
                y1gVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    public vm(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}
