package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kea extends FrameLayout implements e8c {
    private final Path a;
    public io0 b;

    public kea(Activity activity) {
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

    public void setBlurredBackground(io0 io0Var) {
        this.b = io0Var;
        setBackground(io0Var);
    }

    @Override
    public final void updateColors() {
        io0 io0Var = this.b;
        if (io0Var != null) {
            io0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
