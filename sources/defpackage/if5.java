package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class if5 extends TextView {
    public final Paint[] a;
    public final jc5 b;

    public if5(jc5 jc5Var, Context context) {
        super(context);
        this.b = jc5Var;
        this.a = new Paint[jc5Var.k1.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        jc5 jc5Var = this.b;
        int i2 = jc5Var.m1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paintArr[jc5Var.m1]);
        float f = jc5Var.l1;
        if (f > 0.0f && (i = jc5Var.m1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paintArr[jc5Var.m1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if5.onSizeChanged(int, int, int, int):void");
    }
}
