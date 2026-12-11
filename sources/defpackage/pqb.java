package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class pqb extends TableLayout {
    public final ewb a;
    public final rqb b;

    public pqb(rqb rqbVar, Context context, ewb ewbVar) {
        super(context);
        this.b = rqbVar;
        this.a = ewbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        rqb rqbVar = this.b;
        RectF rectF = rqbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = rqbVar.s;
        path.rewind();
        path2 = rqbVar.s;
        path2.addRoundRect(rectF, am.M(6.0f), am.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = rqbVar.r;
        paint.setColor(vo2.f(0.1f, jwb.w0(jwb.d7, this.a), -1));
        paint.setStrokeWidth(am.M(1.0f));
        float height = getHeight();
        if (rqbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = jh6.a0;
        TextView textView = rqbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(am.M(2.0f));
        path3 = rqbVar.s;
        canvas.drawPath(path3, paint);
    }
}
