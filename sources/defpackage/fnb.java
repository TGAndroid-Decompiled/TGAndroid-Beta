package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class fnb extends TableLayout {
    public final vsb a;
    public final hnb b;

    public fnb(hnb hnbVar, Context context, vsb vsbVar) {
        super(context);
        this.b = hnbVar;
        this.a = vsbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        hnb hnbVar = this.b;
        RectF rectF = hnbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = hnbVar.s;
        path.rewind();
        path2 = hnbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = hnbVar.r;
        paint.setColor(yn2.f(0.1f, zsb.v0(zsb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight();
        if (hnbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = ue6.a0;
        TextView textView = hnbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = hnbVar.s;
        canvas.drawPath(path3, paint);
    }
}
