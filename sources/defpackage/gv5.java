package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class gv5 extends FrameLayout {
    public static final int e = 0;
    public bv5 a;
    public fv5 b;
    public ev5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract dv5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(bv5 bv5Var) {
        this.a = bv5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(ev5 ev5Var) {
        this.c = ev5Var;
        if (ev5Var != null) {
            boolean z = this.d;
            ns1 ns1Var = ((bw1) ((ng9) ev5Var).b).a0;
            if (ns1Var != null) {
                ns1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(fv5 fv5Var) {
        this.b = fv5Var;
    }
}
