package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class c56 extends o38 {
    private Path p3;
    public final vk8 q3;

    public c56(vk8 vk8Var, Context context) {
        super(context);
        this.q3 = vk8Var;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        vk8 vk8Var = this.q3;
        barView = vk8Var.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(vk8Var.o1, barView.getLeft() - getLeft(), 0), bm.X1(vk8Var.o1, barView.getTop() - getTop(), 0), bm.X1(vk8Var.o1, barView.getRight() - getLeft(), getWidth()), bm.X1(vk8Var.o1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
