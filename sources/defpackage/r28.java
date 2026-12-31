package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class r28 extends i18 {
    private Path r3;
    public final sdb s3;

    public r28(sdb sdbVar, Context context) {
        super(context);
        this.s3 = sdbVar;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        sdb sdbVar = this.s3;
        barView = sdbVar.getBarView();
        RectF rectF = pm.P;
        rectF.set(pm.Y1(sdbVar.j1, barView.getLeft() - getLeft(), 0), pm.Y1(sdbVar.j1, barView.getTop() - getTop(), 0), pm.Y1(sdbVar.j1, barView.getRight() - getLeft(), getWidth()), pm.Y1(sdbVar.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, pm.M(32.0f), pm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
