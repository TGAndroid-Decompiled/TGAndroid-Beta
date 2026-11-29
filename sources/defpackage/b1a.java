package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class b1a extends FrameLayout {
    private final Path a;
    public final d1a b;

    public b1a(d1a d1aVar, Activity activity) {
        super(activity);
        this.b = d1aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d1a d1aVar = this.b;
        RectF rectF = d1aVar.S;
        if (view != d1aVar.O && view != d1aVar.y) {
            if (view == d1aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + d1aVar.O.getX(), rectF.centerY() + d1aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, hm.R1(d1aVar.U, 0.0f, d1aVar.s), getWidth(), hm.R1(d1aVar.V, getHeight(), d1aVar.s));
                canvas.translate(-d1aVar.Q.getX(), -d1aVar.Q.getY());
                canvas.translate(d1aVar.O.getX() + rectF.left, d1aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / d1aVar.Q.getMeasuredWidth(), rectF.height() / d1aVar.Q.getMeasuredHeight(), d1aVar.Q.getX(), d1aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, hm.R1(d1aVar.U, 0.0f, d1aVar.s), getWidth(), hm.R1(d1aVar.V, getHeight(), d1aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
