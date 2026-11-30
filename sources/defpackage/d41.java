package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class d41 extends FrameLayout {
    public int a;
    public final Rect b;
    public final lm c;
    public final h41 d;

    public d41(h41 h41Var, Context context) {
        super(context);
        this.d = h41Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new lm(220L, this, t43.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        h41 h41Var = this.d;
        float e = this.c.e(false, h41Var.n.getWidth()) / 2.0f;
        float y = h41Var.n.getY();
        float scaleY = 1.0f - h41Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (h41Var.n.getScaleX() * e)), (int) ((scaleY * h41Var.n.getHeight()) + y), (int) ((h41Var.n.getScaleX() * e) + width), (int) (h41Var.n.getY() + h41Var.n.getHeight()));
        h41Var.r.setBounds(rect);
        h41Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h41 h41Var = this.d;
        h41Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, gl.M(36.0f) + h41Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
