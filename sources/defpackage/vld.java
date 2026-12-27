package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class vld extends TableLayout {
    public final krd a;
    public final xld b;

    public vld(xld xldVar, Context context, krd krdVar) {
        super(context);
        this.b = xldVar;
        this.a = krdVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        xld xldVar = this.b;
        RectF rectF = xldVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = xldVar.s;
        path.rewind();
        path2 = xldVar.s;
        path2.addRoundRect(rectF, an.M(6.0f), an.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = xldVar.r;
        paint.setColor(gr2.f(0.1f, ord.u0(ord.X6, this.a), -1));
        paint.setStrokeWidth(an.M(1.0f));
        float height = getHeight();
        if (xldVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = qo6.a0;
        TextView textView = xldVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(an.M(2.0f));
        path3 = xldVar.s;
        canvas.drawPath(path3, paint);
    }
}
