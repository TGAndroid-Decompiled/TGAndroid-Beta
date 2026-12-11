package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class t3a extends FrameLayout implements bwb {
    private final Path a;
    public rm0 b;

    public t3a(Activity activity) {
        super(activity);
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.rewind();
        this.a.addRoundRect(am.M(9.0f), am.M(9.0f), i - am.M(9.0f), i2 - am.M(9.0f), am.M(16.0f), am.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(rm0 rm0Var) {
        this.b = rm0Var;
        setBackground(rm0Var);
    }

    @Override
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
