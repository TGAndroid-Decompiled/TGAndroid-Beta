package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class p0c extends TableLayout {
    public final f6c a;
    public final r0c b;

    public p0c(r0c r0cVar, Context context, f6c f6cVar) {
        super(context);
        this.b = r0cVar;
        this.a = f6cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        r0c r0cVar = this.b;
        RectF rectF = r0cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = r0cVar.s;
        path.rewind();
        path2 = r0cVar.s;
        path2.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = r0cVar.r;
        paint.setColor(lq2.f(0.1f, j6c.u0(j6c.X6, this.a), -1));
        paint.setStrokeWidth(cm.M(1.0f));
        float height = getHeight();
        if (r0cVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = on6.a0;
        TextView textView = r0cVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(cm.M(2.0f));
        path3 = r0cVar.s;
        canvas.drawPath(path3, paint);
    }
}
