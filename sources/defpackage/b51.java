package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class b51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final um c;
    public final f51 d;

    public b51(f51 f51Var, Context context) {
        super(context);
        this.d = f51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new um(220L, this, j63.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        f51 f51Var = this.d;
        float e = this.c.e(false, f51Var.n.getWidth()) / 2.0f;
        float y = f51Var.n.getY();
        float scaleY = 1.0f - f51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (f51Var.n.getScaleX() * e)), (int) ((scaleY * f51Var.n.getHeight()) + y), (int) ((f51Var.n.getScaleX() * e) + width), (int) (f51Var.n.getY() + f51Var.n.getHeight()));
        f51Var.r.setBounds(rect);
        f51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        f51 f51Var = this.d;
        f51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, pl.M(36.0f) + f51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
