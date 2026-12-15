package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class b7a extends FrameLayout {
    private final Path a;
    public final d7a b;

    public b7a(d7a d7aVar, Activity activity) {
        super(activity);
        this.b = d7aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d7a d7aVar = this.b;
        RectF rectF = d7aVar.S;
        if (view != d7aVar.O && view != d7aVar.y) {
            if (view == d7aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + d7aVar.O.getX(), rectF.centerY() + d7aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, bm.U1(d7aVar.U, 0.0f, d7aVar.s), getWidth(), bm.U1(d7aVar.V, getHeight(), d7aVar.s));
                canvas.translate(-d7aVar.Q.getX(), -d7aVar.Q.getY());
                canvas.translate(d7aVar.O.getX() + rectF.left, d7aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / d7aVar.Q.getMeasuredWidth(), rectF.height() / d7aVar.Q.getMeasuredHeight(), d7aVar.Q.getX(), d7aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, bm.U1(d7aVar.U, 0.0f, d7aVar.s), getWidth(), bm.U1(d7aVar.V, getHeight(), d7aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
