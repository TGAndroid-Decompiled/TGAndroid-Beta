package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class q2c extends TableLayout {
    public final h8c a;
    public final s2c b;

    public q2c(s2c s2cVar, Context context, h8c h8cVar) {
        super(context);
        this.b = s2cVar;
        this.a = h8cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        s2c s2cVar = this.b;
        RectF rectF = s2cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = s2cVar.s;
        path.rewind();
        path2 = s2cVar.s;
        path2.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = s2cVar.r;
        paint.setColor(or2.f(0.1f, l8c.u0(l8c.X6, this.a), -1));
        paint.setStrokeWidth(cn.M(1.0f));
        float height = getHeight();
        if (s2cVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = xo6.a0;
        TextView textView = s2cVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(cn.M(2.0f));
        path3 = s2cVar.s;
        canvas.drawPath(path3, paint);
    }
}
