package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class k1c extends TableLayout {
    public final z6c a;
    public final m1c b;

    public k1c(m1c m1cVar, Context context, z6c z6cVar) {
        super(context);
        this.b = m1cVar;
        this.a = z6cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        m1c m1cVar = this.b;
        RectF rectF = m1cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = m1cVar.s;
        path.rewind();
        path2 = m1cVar.s;
        path2.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = m1cVar.r;
        paint.setColor(mr2.f(0.1f, d7c.u0(d7c.X6, this.a), -1));
        paint.setStrokeWidth(cn.M(1.0f));
        float height = getHeight();
        if (m1cVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = uo6.a0;
        TextView textView = m1cVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(cn.M(2.0f));
        path3 = m1cVar.s;
        canvas.drawPath(path3, paint);
    }
}
