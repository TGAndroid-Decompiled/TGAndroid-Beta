package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class osb extends TableLayout {
    public final cyb a;
    public final qsb b;

    public osb(qsb qsbVar, Context context, cyb cybVar) {
        super(context);
        this.b = qsbVar;
        this.a = cybVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        qsb qsbVar = this.b;
        RectF rectF = qsbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = qsbVar.s;
        path.rewind();
        path2 = qsbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = qsbVar.r;
        paint.setColor(hp2.f(0.1f, gyb.u0(gyb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight();
        if (qsbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = ki6.a0;
        TextView textView = qsbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = qsbVar.s;
        canvas.drawPath(path3, paint);
    }
}
