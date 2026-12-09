package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class pw5 extends FrameLayout {
    public static final int e = 0;
    public kw5 a;
    public ow5 b;
    public nw5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract mw5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(kw5 kw5Var) {
        this.a = kw5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(nw5 nw5Var) {
        this.c = nw5Var;
        if (nw5Var != null) {
            boolean z = this.d;
            ys1 ys1Var = ((kw1) ((a55) nw5Var).b).a0;
            if (ys1Var != null) {
                ys1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(ow5 ow5Var) {
        this.b = ow5Var;
    }
}
