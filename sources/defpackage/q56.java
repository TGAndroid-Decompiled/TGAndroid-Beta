package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
public final class q56 extends FrameLayout {
    Path a;
    public final r56 b;

    public q56(r56 r56Var, Context context) {
        super(context);
        this.b = r56Var;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        r56 r56Var = this.b;
        if (r56Var.h != null) {
            if (r56Var.f) {
                if (view == r56Var.d) {
                    f = r56Var.e;
                    canvas.save();
                    this.a.rewind();
                    this.a.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f * getMeasuredWidth()) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            } else if (view == r56Var.c) {
                f = 1.0f - r56Var.e;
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
