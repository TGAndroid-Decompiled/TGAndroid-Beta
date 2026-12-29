package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class jge extends TableLayout {
    public final ule a;
    public final lge b;

    public jge(lge lgeVar, Context context, ule uleVar) {
        super(context);
        this.b = lgeVar;
        this.a = uleVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        lge lgeVar = this.b;
        RectF rectF = lgeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = lgeVar.s;
        path.rewind();
        path2 = lgeVar.s;
        path2.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = lgeVar.r;
        paint.setColor(so2.f(0.1f, yle.u0(yle.X6, this.a), -1));
        paint.setStrokeWidth(nm.M(1.0f));
        float height = getHeight();
        if (lgeVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = fj6.a0;
        TextView textView = lgeVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(nm.M(2.0f));
        path3 = lgeVar.s;
        canvas.drawPath(path3, paint);
    }
}
