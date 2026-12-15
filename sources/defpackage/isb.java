package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class isb extends TableLayout {
    public final yxb a;
    public final ksb b;

    public isb(ksb ksbVar, Context context, yxb yxbVar) {
        super(context);
        this.b = ksbVar;
        this.a = yxbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        ksb ksbVar = this.b;
        RectF rectF = ksbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = ksbVar.s;
        path.rewind();
        path2 = ksbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = ksbVar.r;
        paint.setColor(hp2.f(0.1f, cyb.u0(cyb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight();
        if (ksbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = hi6.a0;
        TextView textView = ksbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = ksbVar.s;
        canvas.drawPath(path3, paint);
    }
}
