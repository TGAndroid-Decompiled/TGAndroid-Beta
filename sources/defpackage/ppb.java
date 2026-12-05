package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class ppb extends TableLayout {
    public final hvb a;
    public final rpb b;

    public ppb(rpb rpbVar, Context context, hvb hvbVar) {
        super(context);
        this.b = rpbVar;
        this.a = hvbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        rpb rpbVar = this.b;
        RectF rectF = rpbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = rpbVar.s;
        path.rewind();
        path2 = rpbVar.s;
        path2.addRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = rpbVar.r;
        paint.setColor(mo2.f(0.1f, lvb.v0(lvb.d7, this.a), -1));
        paint.setStrokeWidth(pl.M(1.0f));
        float height = getHeight();
        if (rpbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = ag6.a0;
        TextView textView = rpbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(pl.M(2.0f));
        path3 = rpbVar.s;
        canvas.drawPath(path3, paint);
    }
}
