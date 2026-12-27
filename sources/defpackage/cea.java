package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class cea extends FrameLayout implements hrd {
    private final Path a;
    public eo0 b;

    public cea(Activity activity) {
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
        this.a.addRoundRect(an.M(9.0f), an.M(9.0f), i - an.M(9.0f), i2 - an.M(9.0f), an.M(16.0f), an.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(eo0 eo0Var) {
        this.b = eo0Var;
        setBackground(eo0Var);
    }

    @Override
    public final void updateColors() {
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
