package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class lm5 extends TextView {
    public final Paint[] a;
    public final nj5 b;

    public lm5(nj5 nj5Var, Context context) {
        super(context);
        this.b = nj5Var;
        this.a = new Paint[nj5Var.n1.length];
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
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        nj5 nj5Var = this.b;
        int i2 = nj5Var.p1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paintArr[nj5Var.p1]);
        float f = nj5Var.o1;
        if (f > 0.0f && (i = nj5Var.p1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paintArr[nj5Var.p1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm5.onSizeChanged(int, int, int, int):void");
    }
}
