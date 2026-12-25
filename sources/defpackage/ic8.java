package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ic8 extends ya8 {
    private Path r3;
    public final ytb s3;

    public ic8(ytb ytbVar, Context context) {
        super(context);
        this.s3 = ytbVar;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        ytb ytbVar = this.s3;
        barView = ytbVar.getBarView();
        RectF rectF = cn.P;
        rectF.set(cn.Y1(ytbVar.j1, barView.getLeft() - getLeft(), 0), cn.Y1(ytbVar.j1, barView.getTop() - getTop(), 0), cn.Y1(ytbVar.j1, barView.getRight() - getLeft(), getWidth()), cn.Y1(ytbVar.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, cn.M(32.0f), cn.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
