package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
public final class r58 extends FrameLayout {
    Path a;
    public final s58 b;

    public r58(s58 s58Var, Context context) {
        super(context);
        this.b = s58Var;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        s58 s58Var = this.b;
        if (s58Var.h != null) {
            if (s58Var.f) {
                if (view == s58Var.d) {
                    f = s58Var.e;
                    canvas.save();
                    this.a.rewind();
                    this.a.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f * getMeasuredWidth()) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            } else if (view == s58Var.c) {
                f = 1.0f - s58Var.e;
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
