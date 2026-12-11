package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class v38 extends m28 {
    private Path p3;
    public final fjb q3;

    public v38(fjb fjbVar, Context context) {
        super(context);
        this.q3 = fjbVar;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        fjb fjbVar = this.q3;
        barView = fjbVar.getBarView();
        RectF rectF = am.P;
        rectF.set(am.X1(fjbVar.d1, barView.getLeft() - getLeft(), 0), am.X1(fjbVar.d1, barView.getTop() - getTop(), 0), am.X1(fjbVar.d1, barView.getRight() - getLeft(), getWidth()), am.X1(fjbVar.d1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, am.M(32.0f), am.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
