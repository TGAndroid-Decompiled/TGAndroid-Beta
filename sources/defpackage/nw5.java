package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class nw5 extends FrameLayout {
    public static final int e = 0;
    public iw5 a;
    public mw5 b;
    public lw5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract kw5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(iw5 iw5Var) {
        this.a = iw5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(lw5 lw5Var) {
        this.c = lw5Var;
        if (lw5Var != null) {
            boolean z = this.d;
            ws1 ws1Var = ((hw1) ((no6) lw5Var).a).a0;
            if (ws1Var != null) {
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(mw5 mw5Var) {
        this.b = mw5Var;
    }
}
