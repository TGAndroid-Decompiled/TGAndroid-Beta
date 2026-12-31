package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class mpe extends TableLayout {
    public final wue a;
    public final ope b;

    public mpe(ope opeVar, Context context, wue wueVar) {
        super(context);
        this.b = opeVar;
        this.a = wueVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        ope opeVar = this.b;
        RectF rectF = opeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = opeVar.s;
        path.rewind();
        path2 = opeVar.s;
        path2.addRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = opeVar.r;
        paint.setColor(en2.f(0.1f, ave.u0(ave.X6, this.a), -1));
        paint.setStrokeWidth(pm.M(1.0f));
        float height = getHeight();
        if (opeVar.H.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = rf6.a0;
        TextView textView = opeVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(pm.M(2.0f));
        path3 = opeVar.s;
        canvas.drawPath(path3, paint);
    }
}
