package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class cmb extends TableLayout {
    public final trb a;
    public final emb b;

    public cmb(emb embVar, Context context, trb trbVar) {
        super(context);
        this.b = embVar;
        this.a = trbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        emb embVar = this.b;
        RectF rectF = embVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = embVar.s;
        path.rewind();
        path2 = embVar.s;
        path2.addRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = embVar.r;
        paint.setColor(fn2.f(0.1f, xrb.v0(xrb.d7, this.a), -1));
        paint.setStrokeWidth(hl.M(1.0f));
        float height = getHeight();
        if (embVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = xd6.a0;
        TextView textView = embVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(hl.M(2.0f));
        path3 = embVar.s;
        canvas.drawPath(path3, paint);
    }
}
