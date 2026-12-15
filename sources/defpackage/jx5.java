package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class jx5 extends FrameLayout {
    public static final int e = 0;
    public ex5 a;
    public ix5 b;
    public hx5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract gx5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ex5 ex5Var) {
        this.a = ex5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(hx5 hx5Var) {
        this.c = hx5Var;
        if (hx5Var != null) {
            boolean z = this.d;
            ws1 ws1Var = ((gw1) ((ui9) hx5Var).a).a0;
            if (ws1Var != null) {
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(ix5 ix5Var) {
        this.b = ix5Var;
    }
}
