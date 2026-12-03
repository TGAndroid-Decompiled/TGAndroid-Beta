package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class bob extends TableLayout {
    public final rtb a;
    public final dob b;

    public bob(dob dobVar, Context context, rtb rtbVar) {
        super(context);
        this.b = dobVar;
        this.a = rtbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        dob dobVar = this.b;
        RectF rectF = dobVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = dobVar.s;
        path.rewind();
        path2 = dobVar.s;
        path2.addRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = dobVar.r;
        paint.setColor(lo2.f(0.1f, wtb.v0(wtb.d7, this.a), -1));
        paint.setStrokeWidth(ol.M(1.0f));
        float height = getHeight();
        if (dobVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = of6.a0;
        TextView textView = dobVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(ol.M(2.0f));
        path3 = dobVar.s;
        canvas.drawPath(path3, paint);
    }
}
