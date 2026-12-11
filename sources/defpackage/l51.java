package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class l51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final fn c;
    public final p51 d;

    public l51(p51 p51Var, Context context) {
        super(context);
        this.d = p51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new fn(220L, this, r63.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        p51 p51Var = this.d;
        float e = this.c.e(false, p51Var.n.getWidth()) / 2.0f;
        float y = p51Var.n.getY();
        float scaleY = 1.0f - p51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (p51Var.n.getScaleX() * e)), (int) ((scaleY * p51Var.n.getHeight()) + y), (int) ((p51Var.n.getScaleX() * e) + width), (int) (p51Var.n.getY() + p51Var.n.getHeight()));
        p51Var.r.setBounds(rect);
        p51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p51 p51Var = this.d;
        p51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, am.M(36.0f) + p51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
