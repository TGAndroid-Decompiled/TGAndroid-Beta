package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class sb8 extends ia8 {
    private Path s3;
    public final vsb t3;

    public sb8(vsb vsbVar, Context context) {
        super(context);
        this.t3 = vsbVar;
        this.s3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        vsb vsbVar = this.t3;
        barView = vsbVar.getBarView();
        RectF rectF = cm.P;
        rectF.set(cm.X1(vsbVar.h1, barView.getLeft() - getLeft(), 0), cm.X1(vsbVar.h1, barView.getTop() - getTop(), 0), cm.X1(vsbVar.h1, barView.getRight() - getLeft(), getWidth()), cm.X1(vsbVar.h1, barView.getBottom() - getTop(), getHeight()));
        this.s3.rewind();
        this.s3.addRoundRect(rectF, cm.M(32.0f), cm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.s3);
        super.draw(canvas);
        canvas.restore();
    }
}
