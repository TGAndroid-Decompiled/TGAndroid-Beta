package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class j58 extends z38 {
    private Path r3;
    public final bjb s3;

    public j58(bjb bjbVar, Context context) {
        super(context);
        this.s3 = bjbVar;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        bjb bjbVar = this.s3;
        barView = bjbVar.getBarView();
        RectF rectF = nm.P;
        rectF.set(nm.Y1(bjbVar.j1, barView.getLeft() - getLeft(), 0), nm.Y1(bjbVar.j1, barView.getTop() - getTop(), 0), nm.Y1(bjbVar.j1, barView.getRight() - getLeft(), getWidth()), nm.Y1(bjbVar.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, nm.M(32.0f), nm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
