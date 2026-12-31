package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class tu5 extends FrameLayout {
    public static final int e = 0;
    public ou5 a;
    public su5 b;
    public ru5 c;
    public boolean d;

    public final void a(boolean z) {
        xr1 xr1Var;
        if (this.d != z) {
            this.d = z;
            ru5 ru5Var = this.c;
            if (ru5Var != null && (xr1Var = ((dq1) ru5Var).b.e0) != null) {
                xr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract qu5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ou5 ou5Var) {
        this.a = ou5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(ru5 ru5Var) {
        this.c = ru5Var;
        if (ru5Var != null) {
            boolean z = this.d;
            xr1 xr1Var = ((dq1) ru5Var).b.e0;
            if (xr1Var != null) {
                xr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(su5 su5Var) {
        this.b = su5Var;
    }
}
