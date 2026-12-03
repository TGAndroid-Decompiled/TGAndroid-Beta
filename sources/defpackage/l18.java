package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class l18 extends d08 {
    private Path o3;
    public final rgb p3;

    public l18(rgb rgbVar, Context context) {
        super(context);
        this.p3 = rgbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        rgb rgbVar = this.p3;
        barView = rgbVar.getBarView();
        RectF rectF = ol.P;
        rectF.set(ol.V1(rgbVar.x1, barView.getLeft() - getLeft(), 0), ol.V1(rgbVar.x1, barView.getTop() - getTop(), 0), ol.V1(rgbVar.x1, barView.getRight() - getLeft(), getWidth()), ol.V1(rgbVar.x1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, ol.M(32.0f), ol.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
