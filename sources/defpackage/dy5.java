package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class dy5 extends FrameLayout {
    public static final int e = 0;
    public yx5 a;
    public cy5 b;
    public by5 c;
    public boolean d;

    public final void a(boolean z) {
        ts1 ts1Var;
        if (this.d != z) {
            this.d = z;
            by5 by5Var = this.c;
            if (by5Var != null && (ts1Var = ((as1) by5Var).a.e0) != null) {
                ts1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract ay5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(yx5 yx5Var) {
        this.a = yx5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(by5 by5Var) {
        this.c = by5Var;
        if (by5Var != null) {
            boolean z = this.d;
            ts1 ts1Var = ((as1) by5Var).a.e0;
            if (ts1Var != null) {
                ts1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(cy5 cy5Var) {
        this.b = cy5Var;
    }
}
