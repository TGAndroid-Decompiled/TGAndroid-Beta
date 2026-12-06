package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class g3a extends FrameLayout implements kvb {
    private final Path a;
    public lm0 b;

    public g3a(Activity activity) {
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
        this.a.addRoundRect(ul.M(9.0f), ul.M(9.0f), i - ul.M(9.0f), i2 - ul.M(9.0f), ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(lm0 lm0Var) {
        this.b = lm0Var;
        setBackground(lm0Var);
    }

    @Override
    public final void updateColors() {
        lm0 lm0Var = this.b;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
