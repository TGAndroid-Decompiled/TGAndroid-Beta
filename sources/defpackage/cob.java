package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class cob extends TableLayout {
    public final stb a;
    public final eob b;

    public cob(eob eobVar, Context context, stb stbVar) {
        super(context);
        this.b = eobVar;
        this.a = stbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        eob eobVar = this.b;
        RectF rectF = eobVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = eobVar.s;
        path.rewind();
        path2 = eobVar.s;
        path2.addRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = eobVar.r;
        paint.setColor(lo2.f(0.1f, xtb.v0(xtb.d7, this.a), -1));
        paint.setStrokeWidth(ol.M(1.0f));
        float height = getHeight();
        if (eobVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = pf6.a0;
        TextView textView = eobVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(ol.M(2.0f));
        path3 = eobVar.s;
        canvas.drawPath(path3, paint);
    }
}
