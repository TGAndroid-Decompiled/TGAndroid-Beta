package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class a38 extends s18 {
    private Path p3;
    public final oib q3;

    public a38(oib oibVar, Context context) {
        super(context);
        this.q3 = oibVar;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        oib oibVar = this.q3;
        barView = oibVar.getBarView();
        RectF rectF = ul.P;
        rectF.set(ul.W1(oibVar.d1, barView.getLeft() - getLeft(), 0), ul.W1(oibVar.d1, barView.getTop() - getTop(), 0), ul.W1(oibVar.d1, barView.getRight() - getLeft(), getWidth()), ul.W1(oibVar.d1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, ul.M(32.0f), ul.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
