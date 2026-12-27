package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class gga extends FrameLayout {
    private final Path a;
    public final iga b;

    public gga(iga igaVar, Activity activity) {
        super(activity);
        this.b = igaVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        iga igaVar = this.b;
        RectF rectF = igaVar.V;
        if (view != igaVar.R && view != igaVar.y) {
            if (view == igaVar.T) {
                canvas.save();
                if (igaVar.X == null) {
                    this.a.rewind();
                    this.a.addCircle(rectF.centerX() + igaVar.R.getX(), rectF.centerY() + igaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                }
                canvas.clipRect(0.0f, an.V1(igaVar.Y, 0.0f, igaVar.s), getWidth(), an.V1(igaVar.Z, getHeight(), igaVar.s));
                canvas.translate(-igaVar.T.getX(), -igaVar.T.getY());
                canvas.translate(igaVar.R.getX() + rectF.left, igaVar.R.getY() + rectF.top);
                canvas.scale(rectF.width() / igaVar.T.getMeasuredWidth(), rectF.height() / igaVar.T.getMeasuredHeight(), igaVar.T.getX(), igaVar.T.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, an.V1(igaVar.Y, 0.0f, igaVar.s), getWidth(), an.V1(igaVar.Z, getHeight(), igaVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
