package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class e56 extends s38 {
    private Path p3;
    public final yk8 q3;

    public e56(yk8 yk8Var, Context context) {
        super(context);
        this.q3 = yk8Var;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        yk8 yk8Var = this.q3;
        barView = yk8Var.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(yk8Var.o1, barView.getLeft() - getLeft(), 0), bm.X1(yk8Var.o1, barView.getTop() - getTop(), 0), bm.X1(yk8Var.o1, barView.getRight() - getLeft(), getWidth()), bm.X1(yk8Var.o1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
