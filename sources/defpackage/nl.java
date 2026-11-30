package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class nl extends ImageReceiver {
    public final byte K1;
    public final Object L1;

    public nl(Object obj, byte b) {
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
                wl wlVar = (wl) obj;
                wlVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (wlVar.m && C()) {
                    wlVar.m = false;
                    hl.d3(new c1(wlVar, (byte) 13));
                }
                return h0;
            case 1:
                boolean h02 = super.h0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new g0(this, (byte) 19));
                duration.start();
                return h02;
            case 2:
            case 3:
            default:
                return super.h0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    tn8.t(((cf6) ((mb0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), v43.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                t98 t98Var = (t98) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = t98Var.Y0) != null) {
                    runnable.run();
                    t98Var.Y0 = null;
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
                ((wl) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((n82) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                dxc dxcVar = ((cxc) obj).d0;
                int i = dxc.J1;
                dxcVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void s0(int[] iArr) {
        xk8 xk8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                fc2 fc2Var = (fc2) this.L1;
                int[] iArr2 = fc2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = hl.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                lc2 lc2Var = fc2Var.x2;
                if (lc2Var != null && (xk8Var = lc2Var.m) != null) {
                    xk8Var.b.s0(iArr2);
                    return;
                }
                return;
            default:
                super.s0(iArr);
                return;
        }
    }

    public nl(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
