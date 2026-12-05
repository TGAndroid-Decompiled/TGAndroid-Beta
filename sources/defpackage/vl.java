package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class vl extends ImageReceiver {
    public final byte K1;
    public final Object L1;

    public vl(Object obj, byte b) {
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
                em emVar = (em) obj;
                emVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (emVar.m && C()) {
                    emVar.m = false;
                    pl.e3(new c1(emVar, (byte) 13));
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
                    xq8.t(((fh6) ((kc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), j63.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                wc8 wc8Var = (wc8) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = wc8Var.c1) != null) {
                    runnable.run();
                    wc8Var.c1 = null;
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
                ((em) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((u92) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                t0d t0dVar = ((s0d) obj).d0;
                int i = t0d.J1;
                t0dVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void s0(int[] iArr) {
        zn8 zn8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                ld2 ld2Var = (ld2) this.L1;
                int[] iArr2 = ld2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = pl.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                rd2 rd2Var = ld2Var.x2;
                if (rd2Var != null && (zn8Var = rd2Var.m) != null) {
                    zn8Var.b.s0(iArr2);
                    return;
                }
                return;
            default:
                super.s0(iArr);
                return;
        }
    }

    public vl(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
