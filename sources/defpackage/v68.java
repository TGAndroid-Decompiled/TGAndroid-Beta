package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class v68 extends k58 {
    private Path o3;
    public final bnb p3;

    public v68(bnb bnbVar, Context context) {
        super(context);
        this.p3 = bnbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        bnb bnbVar = this.p3;
        barView = bnbVar.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.Y1(bnbVar.g1, barView.getLeft() - getLeft(), 0), bm.Y1(bnbVar.g1, barView.getTop() - getTop(), 0), bm.Y1(bnbVar.g1, barView.getRight() - getLeft(), getWidth()), bm.Y1(bnbVar.g1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
