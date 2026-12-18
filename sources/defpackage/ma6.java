package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ma6 extends ia8 {
    private Path s3;
    public final sr8 t3;

    public ma6(sr8 sr8Var, Context context) {
        super(context);
        this.t3 = sr8Var;
        this.s3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        sr8 sr8Var = this.t3;
        barView = sr8Var.getBarView();
        RectF rectF = cm.P;
        rectF.set(cm.X1(sr8Var.r1, barView.getLeft() - getLeft(), 0), cm.X1(sr8Var.r1, barView.getTop() - getTop(), 0), cm.X1(sr8Var.r1, barView.getRight() - getLeft(), getWidth()), cm.X1(sr8Var.r1, barView.getBottom() - getTop(), getHeight()));
        this.s3.rewind();
        this.s3.addRoundRect(rectF, cm.M(32.0f), cm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.s3);
        super.draw(canvas);
        canvas.restore();
    }
}
