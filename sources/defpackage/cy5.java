package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class cy5 extends FrameLayout {
    public static final int e = 0;
    public xx5 a;
    public by5 b;
    public ay5 c;
    public boolean d;

    public final void a(boolean z) {
        rs1 rs1Var;
        if (this.d != z) {
            this.d = z;
            ay5 ay5Var = this.c;
            if (ay5Var != null && (rs1Var = ((yr1) ay5Var).a.e0) != null) {
                rs1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract zx5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(xx5 xx5Var) {
        this.a = xx5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(ay5 ay5Var) {
        this.c = ay5Var;
        if (ay5Var != null) {
            boolean z = this.d;
            rs1 rs1Var = ((yr1) ay5Var).a.e0;
            if (rs1Var != null) {
                rs1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(by5 by5Var) {
        this.b = by5Var;
    }
}
