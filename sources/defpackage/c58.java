package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class c58 extends t38 {
    private Path p3;
    public final blb q3;

    public c58(blb blbVar, Context context) {
        super(context);
        this.q3 = blbVar;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        blb blbVar = this.q3;
        barView = blbVar.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(blbVar.e1, barView.getLeft() - getLeft(), 0), bm.X1(blbVar.e1, barView.getTop() - getTop(), 0), bm.X1(blbVar.e1, barView.getRight() - getLeft(), getWidth()), bm.X1(blbVar.e1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
