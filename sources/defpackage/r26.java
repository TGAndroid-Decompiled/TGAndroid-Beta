package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class r26 extends FrameLayout {
    public static final int e = 0;
    public m26 a;
    public q26 b;
    public p26 c;
    public boolean d;

    public final void a(boolean z) {
        ot1 ot1Var;
        if (this.d != z) {
            this.d = z;
            p26 p26Var = this.c;
            if (p26Var != null && (ot1Var = ((zw1) ((uu6) p26Var).a).d0) != null) {
                ot1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract o26 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(m26 m26Var) {
        this.a = m26Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(p26 p26Var) {
        this.c = p26Var;
        if (p26Var != null) {
            boolean z = this.d;
            ot1 ot1Var = ((zw1) ((uu6) p26Var).a).d0;
            if (ot1Var != null) {
                ot1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(q26 q26Var) {
        this.b = q26Var;
    }
}
