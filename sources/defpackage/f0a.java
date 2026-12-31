package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class f0a extends FrameLayout implements tue {
    private final Path a;
    public cn0 b;

    public f0a(Activity activity) {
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
        this.a.addRoundRect(pm.M(9.0f), pm.M(9.0f), i - pm.M(9.0f), i2 - pm.M(9.0f), pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(cn0 cn0Var) {
        this.b = cn0Var;
        setBackground(cn0Var);
    }

    @Override
    public final void updateColors() {
        cn0 cn0Var = this.b;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
