package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class on5 extends TextView {
    public final Paint[] a;
    public final rk5 b;

    public on5(rk5 rk5Var, Context context) {
        super(context);
        this.b = rk5Var;
        this.a = new Paint[rk5Var.n1.length];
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
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        rk5 rk5Var = this.b;
        int i2 = rk5Var.p1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paintArr[rk5Var.p1]);
        float f = rk5Var.o1;
        if (f > 0.0f && (i = rk5Var.p1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paintArr[rk5Var.p1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on5.onSizeChanged(int, int, int, int):void");
    }
}
