package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
public final class p58 extends FrameLayout {
    Path a;
    public final q58 b;

    public p58(q58 q58Var, Context context) {
        super(context);
        this.b = q58Var;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        q58 q58Var = this.b;
        if (q58Var.h != null) {
            if (q58Var.f) {
                if (view == q58Var.d) {
                    f = q58Var.e;
                    canvas.save();
                    this.a.rewind();
                    this.a.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f * getMeasuredWidth()) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            } else if (view == q58Var.c) {
                f = 1.0f - q58Var.e;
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
