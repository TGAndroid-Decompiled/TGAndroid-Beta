package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class h56 extends v38 {
    private Path p3;
    public final bl8 q3;

    public h56(bl8 bl8Var, Context context) {
        super(context);
        this.q3 = bl8Var;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        bl8 bl8Var = this.q3;
        barView = bl8Var.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(bl8Var.o1, barView.getLeft() - getLeft(), 0), bm.X1(bl8Var.o1, barView.getTop() - getTop(), 0), bm.X1(bl8Var.o1, barView.getRight() - getLeft(), getWidth()), bm.X1(bl8Var.o1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
