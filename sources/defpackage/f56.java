package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class f56 extends t38 {
    private Path p3;
    public final zk8 q3;

    public f56(zk8 zk8Var, Context context) {
        super(context);
        this.q3 = zk8Var;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        zk8 zk8Var = this.q3;
        barView = zk8Var.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(zk8Var.o1, barView.getLeft() - getLeft(), 0), bm.X1(zk8Var.o1, barView.getTop() - getTop(), 0), bm.X1(zk8Var.o1, barView.getRight() - getLeft(), getWidth()), bm.X1(zk8Var.o1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
