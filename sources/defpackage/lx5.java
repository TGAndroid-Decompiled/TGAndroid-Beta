package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class lx5 extends FrameLayout {
    public static final int e = 0;
    public gx5 a;
    public kx5 b;
    public jx5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract ix5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(gx5 gx5Var) {
        this.a = gx5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(jx5 jx5Var) {
        this.c = jx5Var;
        if (jx5Var != null) {
            boolean z = this.d;
            ws1 ws1Var = ((gw1) ((xi9) jx5Var).a).a0;
            if (ws1Var != null) {
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(kx5 kx5Var) {
        this.b = kx5Var;
    }
}
