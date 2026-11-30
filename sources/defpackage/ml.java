package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
public final class ml extends ImageReceiver {
    public final byte K1;
    public final Object L1;

    public ml(Object obj, byte b) {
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
                vl vlVar = (vl) obj;
                vlVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (vlVar.m && C()) {
                    vlVar.m = false;
                    gl.d3(new c1(vlVar, (byte) 13));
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
                    km8.t(((xd6) ((mb0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), t43.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                m88 m88Var = (m88) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = m88Var.S0) != null) {
                    runnable.run();
                    m88Var.S0 = null;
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
                ((vl) obj).j();
                super.invalidate();
                return;
            case 2:
                View view = ((m82) obj).b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.invalidate();
                tvc tvcVar = ((svc) obj).d0;
                int i = tvc.J1;
                tvcVar.h0();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void s0(int[] iArr) {
        oj8 oj8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                ec2 ec2Var = (ec2) this.L1;
                int[] iArr2 = ec2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = gl.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                kc2 kc2Var = ec2Var.x2;
                if (kc2Var != null && (oj8Var = kc2Var.m) != null) {
                    oj8Var.b.s0(iArr2);
                    return;
                }
                return;
            default:
                super.s0(iArr);
                return;
        }
    }

    public ml(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
