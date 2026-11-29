package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class flb extends TableLayout {
    public final wqb a;
    public final hlb b;

    public flb(hlb hlbVar, Context context, wqb wqbVar) {
        super(context);
        this.b = hlbVar;
        this.a = wqbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        hlb hlbVar = this.b;
        RectF rectF = hlbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = hlbVar.s;
        path.rewind();
        path2 = hlbVar.s;
        path2.addRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = hlbVar.r;
        paint.setColor(co2.f(0.1f, brb.v0(brb.d7, this.a), -1));
        paint.setStrokeWidth(hm.L(1.0f));
        float height = getHeight();
        if (hlbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = nd6.a0;
        TextView textView = hlbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(hm.L(2.0f));
        path3 = hlbVar.s;
        canvas.drawPath(path3, paint);
    }
}
