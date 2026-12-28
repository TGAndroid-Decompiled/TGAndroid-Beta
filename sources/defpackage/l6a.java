package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class l6a extends FrameLayout {
    private final Path a;
    public final n6a b;

    public l6a(n6a n6aVar, Activity activity) {
        super(activity);
        this.b = n6aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n6a n6aVar = this.b;
        RectF rectF = n6aVar.V;
        if (view != n6aVar.R && view != n6aVar.y) {
            if (view == n6aVar.T) {
                canvas.save();
                if (n6aVar.X == null) {
                    this.a.rewind();
                    this.a.addCircle(rectF.centerX() + n6aVar.R.getX(), rectF.centerY() + n6aVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                }
                canvas.clipRect(0.0f, nm.V1(n6aVar.Y, 0.0f, n6aVar.s), getWidth(), nm.V1(n6aVar.Z, getHeight(), n6aVar.s));
                canvas.translate(-n6aVar.T.getX(), -n6aVar.T.getY());
                canvas.translate(n6aVar.R.getX() + rectF.left, n6aVar.R.getY() + rectF.top);
                canvas.scale(rectF.width() / n6aVar.T.getMeasuredWidth(), rectF.height() / n6aVar.T.getMeasuredHeight(), n6aVar.T.getX(), n6aVar.T.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, nm.V1(n6aVar.Y, 0.0f, n6aVar.s), getWidth(), nm.V1(n6aVar.Z, getHeight(), n6aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
