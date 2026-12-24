package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class hm extends ImageReceiver {
    public final byte J1;
    public final Object K1;

    public hm(Object obj, byte b) {
        super(null);
        this.J1 = b;
        this.K1 = obj;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.J1;
        Object obj = this.K1;
        switch (b) {
            case 0:
                qm qmVar = (qm) obj;
                qmVar.j();
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (qmVar.m && B()) {
                    qmVar.m = false;
                    bm.g3(new c1(qmVar, (byte) 15));
                }
                return f0;
            case 1:
                boolean f02 = super.f0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new g0(this, (byte) 20));
                duration.start();
                return f02;
            case 2:
            case 3:
            default:
                return super.f0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    vu8.u(((bk6) ((vc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), a73.k, 250L);
                }
                return super.f0(drawable, str, i, z, i2);
            case 5:
                vg8 vg8Var = (vg8) obj;
                boolean f03 = super.f0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = vg8Var.J0) != null) {
                    runnable.run();
                    vg8Var.J0 = null;
                }
                return f03;
            case 6:
                boolean f04 = super.f0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                return f04;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.J1;
        Object obj = this.K1;
        switch (b) {
            case 0:
                ((qm) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((aa2) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                x6d x6dVar = ((w6d) obj).d0;
                int i = x6d.J1;
                x6dVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void q0(int[] iArr) {
        zr8 zr8Var;
        switch (this.J1) {
            case 3:
                super.q0(iArr);
                yd2 yd2Var = (yd2) this.K1;
                int[] iArr2 = yd2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = bm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                ee2 ee2Var = yd2Var.x2;
                if (ee2Var != null && (zr8Var = ee2Var.m) != null) {
                    zr8Var.b.q0(iArr2);
                    return;
                }
                return;
            default:
                super.q0(iArr);
                return;
        }
    }

    public hm(Object obj, View view, byte b) {
        super(view);
        this.J1 = b;
        this.K1 = obj;
    }
}
