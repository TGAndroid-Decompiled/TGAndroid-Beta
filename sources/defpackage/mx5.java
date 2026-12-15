package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class mx5 extends FrameLayout {
    public static final int e = 0;
    public hx5 a;
    public lx5 b;
    public kx5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract jx5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(hx5 hx5Var) {
        this.a = hx5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(kx5 kx5Var) {
        this.c = kx5Var;
        if (kx5Var != null) {
            boolean z = this.d;
            ws1 ws1Var = ((gw1) ((yi9) kx5Var).a).a0;
            if (ws1Var != null) {
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(lx5 lx5Var) {
        this.b = lx5Var;
    }
}
