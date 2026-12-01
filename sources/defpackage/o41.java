package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class o41 extends FrameLayout {
    public int a;
    public final Rect b;
    public final lm c;
    public final s41 d;

    public o41(s41 s41Var, Context context) {
        super(context);
        this.d = s41Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new lm(220L, this, q53.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        s41 s41Var = this.d;
        float e = this.c.e(false, s41Var.n.getWidth()) / 2.0f;
        float y = s41Var.n.getY();
        float scaleY = 1.0f - s41Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (s41Var.n.getScaleX() * e)), (int) ((scaleY * s41Var.n.getHeight()) + y), (int) ((s41Var.n.getScaleX() * e) + width), (int) (s41Var.n.getY() + s41Var.n.getHeight()));
        s41Var.r.setBounds(rect);
        s41Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        s41 s41Var = this.d;
        s41Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, gl.M(36.0f) + s41Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
