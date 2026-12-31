package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class g2a extends FrameLayout {
    private final Path a;
    public final i2a b;

    public g2a(i2a i2aVar, Activity activity) {
        super(activity);
        this.b = i2aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i2a i2aVar = this.b;
        RectF rectF = i2aVar.V;
        if (view != i2aVar.R && view != i2aVar.y) {
            if (view == i2aVar.T) {
                canvas.save();
                if (i2aVar.X == null) {
                    this.a.rewind();
                    this.a.addCircle(rectF.centerX() + i2aVar.R.getX(), rectF.centerY() + i2aVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                }
                canvas.clipRect(0.0f, pm.V1(i2aVar.Y, 0.0f, i2aVar.s), getWidth(), pm.V1(i2aVar.Z, getHeight(), i2aVar.s));
                canvas.translate(-i2aVar.T.getX(), -i2aVar.T.getY());
                canvas.translate(i2aVar.R.getX() + rectF.left, i2aVar.R.getY() + rectF.top);
                canvas.scale(rectF.width() / i2aVar.T.getMeasuredWidth(), rectF.height() / i2aVar.T.getMeasuredHeight(), i2aVar.T.getX(), i2aVar.T.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, pm.V1(i2aVar.Y, 0.0f, i2aVar.s), getWidth(), pm.V1(i2aVar.Z, getHeight(), i2aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
