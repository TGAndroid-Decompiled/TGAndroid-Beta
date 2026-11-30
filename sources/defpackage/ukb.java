package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class ukb extends TableLayout {
    public final kqb a;
    public final wkb b;

    public ukb(wkb wkbVar, Context context, kqb kqbVar) {
        super(context);
        this.b = wkbVar;
        this.a = kqbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        wkb wkbVar = this.b;
        RectF rectF = wkbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = wkbVar.s;
        path.rewind();
        path2 = wkbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = wkbVar.r;
        paint.setColor(en2.f(0.1f, pqb.v0(pqb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight();
        if (wkbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = sc6.a0;
        TextView textView = wkbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = wkbVar.s;
        canvas.drawPath(path3, paint);
    }
}
