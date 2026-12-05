package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class b5a extends FrameLayout {
    private final Path a;
    public final d5a b;

    public b5a(d5a d5aVar, Activity activity) {
        super(activity);
        this.b = d5aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d5a d5aVar = this.b;
        RectF rectF = d5aVar.S;
        if (view != d5aVar.O && view != d5aVar.y) {
            if (view == d5aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + d5aVar.O.getX(), rectF.centerY() + d5aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, pl.T1(d5aVar.U, 0.0f, d5aVar.s), getWidth(), pl.T1(d5aVar.V, getHeight(), d5aVar.s));
                canvas.translate(-d5aVar.Q.getX(), -d5aVar.Q.getY());
                canvas.translate(d5aVar.O.getX() + rectF.left, d5aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / d5aVar.Q.getMeasuredWidth(), rectF.height() / d5aVar.Q.getMeasuredHeight(), d5aVar.Q.getX(), d5aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, pl.T1(d5aVar.U, 0.0f, d5aVar.s), getWidth(), pl.T1(d5aVar.V, getHeight(), d5aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
