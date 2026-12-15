package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class hm extends ImageReceiver {
    public final byte K1;
    public final Object L1;

    public hm(Object obj, byte b) {
        super(null);
        this.K1 = b;
        this.L1 = obj;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                qm qmVar = (qm) obj;
                qmVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (qmVar.m && C()) {
                    qmVar.m = false;
                    bm.f3(new c1(qmVar, (byte) 15));
                }
                return h0;
            case 1:
                boolean h02 = super.h0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new g0(this, (byte) 20));
                duration.start();
                return h02;
            case 2:
            case 3:
            default:
                return super.h0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    zs8.u(((kj6) ((vc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), f73.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                bf8 bf8Var = (bf8) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = bf8Var.J0) != null) {
                    runnable.run();
                    bf8Var.J0 = null;
                }
                return h03;
            case 6:
                boolean h04 = super.h0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).u1();
                return h04;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                ((qm) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((ba2) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                e3d e3dVar = ((d3d) obj).d0;
                int i = e3d.J1;
                e3dVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void s0(int[] iArr) {
        dq8 dq8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                yd2 yd2Var = (yd2) this.L1;
                int[] iArr2 = yd2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = bm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                ee2 ee2Var = yd2Var.x2;
                if (ee2Var != null && (dq8Var = ee2Var.m) != null) {
                    dq8Var.b.s0(iArr2);
                    return;
                }
                return;
            default:
                super.s0(iArr);
                return;
        }
    }

    public hm(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
