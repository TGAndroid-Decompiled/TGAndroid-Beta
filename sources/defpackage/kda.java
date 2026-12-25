package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kda extends FrameLayout implements w6c {
    private final Path a;
    public ho0 b;

    public kda(Activity activity) {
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
        this.a.addRoundRect(cn.M(9.0f), cn.M(9.0f), i - cn.M(9.0f), i2 - cn.M(9.0f), cn.M(16.0f), cn.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(ho0 ho0Var) {
        this.b = ho0Var;
        setBackground(ho0Var);
    }

    @Override
    public final void updateColors() {
        ho0 ho0Var = this.b;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
