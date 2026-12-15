package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ox5 extends FrameLayout {
    public static final int e = 0;
    public jx5 a;
    public nx5 b;
    public mx5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract lx5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(jx5 jx5Var) {
        this.a = jx5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(mx5 mx5Var) {
        this.c = mx5Var;
        if (mx5Var != null) {
            boolean z = this.d;
            ws1 ws1Var = ((gw1) ((aj9) mx5Var).a).a0;
            if (ws1Var != null) {
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(nx5 nx5Var) {
        this.b = nx5Var;
    }
}
