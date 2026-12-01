package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
public final class f18 extends FrameLayout {
    Path a;
    public final g18 b;

    public f18(g18 g18Var, Context context) {
        super(context);
        this.b = g18Var;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        g18 g18Var = this.b;
        if (g18Var.h != null) {
            if (g18Var.f) {
                if (view == g18Var.d) {
                    f = g18Var.e;
                    canvas.save();
                    this.a.rewind();
                    this.a.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f * getMeasuredWidth()) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            } else if (view == g18Var.c) {
                f = 1.0f - g18Var.e;
                canvas.save();
                this.a.rewind();
                this.a.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f * getMeasuredWidth()) / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
