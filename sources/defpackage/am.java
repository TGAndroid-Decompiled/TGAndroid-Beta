package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class am extends ImageReceiver {
    public final byte K1;
    public final Object L1;

    public am(Object obj, byte b) {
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
                jm jmVar = (jm) obj;
                jmVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (jmVar.m && C()) {
                    jmVar.m = false;
                    ul.e3(new c1(jmVar, (byte) 13));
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
                    er8.t(((kh6) ((pc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), n63.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                dd8 dd8Var = (dd8) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = dd8Var.I0) != null) {
                    runnable.run();
                    dd8Var.I0 = null;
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
                ((jm) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((z92) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                a1d a1dVar = ((z0d) obj).d0;
                int i = a1d.J1;
                a1dVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void s0(int[] iArr) {
        go8 go8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                qd2 qd2Var = (qd2) this.L1;
                int[] iArr2 = qd2Var.S0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = ul.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                wd2 wd2Var = qd2Var.w2;
                if (wd2Var != null && (go8Var = wd2Var.m) != null) {
                    go8Var.b.s0(iArr2);
                    return;
                }
                return;
            default:
                super.s0(iArr);
                return;
        }
    }

    public am(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
