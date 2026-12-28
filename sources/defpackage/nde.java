package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class nde extends TableLayout {
    public final wie a;
    public final pde b;

    public nde(pde pdeVar, Context context, wie wieVar) {
        super(context);
        this.b = pdeVar;
        this.a = wieVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        pde pdeVar = this.b;
        RectF rectF = pdeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = pdeVar.s;
        path.rewind();
        path2 = pdeVar.s;
        path2.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = pdeVar.r;
        paint.setColor(ro2.f(0.1f, aje.u0(aje.X6, this.a), -1));
        paint.setStrokeWidth(nm.M(1.0f));
        float height = getHeight();
        if (pdeVar.H.getVisibility() == 0) {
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
        TextView textView = pdeVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(nm.M(2.0f));
        path3 = pdeVar.s;
        canvas.drawPath(path3, paint);
    }
}
