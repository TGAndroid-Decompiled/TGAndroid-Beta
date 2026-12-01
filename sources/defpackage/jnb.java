package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class jnb extends TableLayout {
    public final atb a;
    public final lnb b;

    public jnb(lnb lnbVar, Context context, atb atbVar) {
        super(context);
        this.b = lnbVar;
        this.a = atbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        lnb lnbVar = this.b;
        RectF rectF = lnbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = lnbVar.s;
        path.rewind();
        path2 = lnbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = lnbVar.r;
        paint.setColor(yn2.f(0.1f, etb.v0(etb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight();
        if (lnbVar.E.getVisibility() == 0) {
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
        TextView textView = lnbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = lnbVar.s;
        canvas.drawPath(path3, paint);
    }
}
