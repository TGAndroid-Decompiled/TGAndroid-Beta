package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class uub extends TableLayout {
    public final k0c a;
    public final wub b;

    public uub(wub wubVar, Context context, k0c k0cVar) {
        super(context);
        this.b = wubVar;
        this.a = k0cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        wub wubVar = this.b;
        RectF rectF = wubVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = wubVar.s;
        path.rewind();
        path2 = wubVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = wubVar.r;
        paint.setColor(fp2.f(0.1f, p0c.u0(p0c.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight();
        if (wubVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = wi6.a0;
        TextView textView = wubVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = wubVar.s;
        canvas.drawPath(path3, paint);
    }
}
