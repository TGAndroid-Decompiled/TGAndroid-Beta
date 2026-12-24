package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class id8 extends xb8 {
    private Path r3;
    public final xub s3;

    public id8(xub xubVar, Context context) {
        super(context);
        this.s3 = xubVar;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        xub xubVar = this.s3;
        barView = xubVar.getBarView();
        RectF rectF = cn.P;
        rectF.set(cn.Y1(xubVar.j1, barView.getLeft() - getLeft(), 0), cn.Y1(xubVar.j1, barView.getTop() - getTop(), 0), cn.Y1(xubVar.j1, barView.getRight() - getLeft(), getWidth()), cn.Y1(xubVar.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, cn.M(32.0f), cn.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
