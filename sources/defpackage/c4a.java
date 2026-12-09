package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class c4a extends FrameLayout implements fwb {
    private final Path a;
    public qm0 b;

    public c4a(Activity activity) {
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
        this.a.addRoundRect(bm.M(9.0f), bm.M(9.0f), i - bm.M(9.0f), i2 - bm.M(9.0f), bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(qm0 qm0Var) {
        this.b = qm0Var;
        setBackground(qm0Var);
    }

    @Override
    public final void updateColors() {
        qm0 qm0Var = this.b;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
