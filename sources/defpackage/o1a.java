package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class o1a extends FrameLayout implements otb {
    private final Path a;
    public gm0 b;

    public o1a(Activity activity) {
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
        this.a.addRoundRect(ol.M(9.0f), ol.M(9.0f), i - ol.M(9.0f), i2 - ol.M(9.0f), ol.M(16.0f), ol.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(gm0 gm0Var) {
        this.b = gm0Var;
        setBackground(gm0Var);
    }

    @Override
    public final void updateColors() {
        gm0 gm0Var = this.b;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
