package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class v36 extends FrameLayout {
    public static final int e = 0;
    public q36 a;
    public u36 b;
    public t36 c;
    public boolean d;

    public final void a(boolean z) {
        ju1 ju1Var;
        if (this.d != z) {
            this.d = z;
            t36 t36Var = this.c;
            if (t36Var != null && (ju1Var = ((wx1) ((bw6) t36Var).a).e0) != null) {
                ju1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract s36 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(q36 q36Var) {
        this.a = q36Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(t36 t36Var) {
        this.c = t36Var;
        if (t36Var != null) {
            boolean z = this.d;
            ju1 ju1Var = ((wx1) ((bw6) t36Var).a).e0;
            if (ju1Var != null) {
                ju1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(u36 u36Var) {
        this.b = u36Var;
    }
}
