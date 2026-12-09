package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class tqb extends TableLayout {
    public final iwb a;
    public final vqb b;

    public tqb(vqb vqbVar, Context context, iwb iwbVar) {
        super(context);
        this.b = vqbVar;
        this.a = iwbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        vqb vqbVar = this.b;
        RectF rectF = vqbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = vqbVar.s;
        path.rewind();
        path2 = vqbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = vqbVar.r;
        paint.setColor(vo2.f(0.1f, nwb.w0(nwb.d7, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight();
        if (vqbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = kh6.a0;
        TextView textView = vqbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = vqbVar.s;
        canvas.drawPath(path3, paint);
    }
}
