package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class jn5 extends TextView {
    public final Paint[] a;
    public final mk5 b;

    public jn5(mk5 mk5Var, Context context) {
        super(context);
        this.b = mk5Var;
        this.a = new Paint[mk5Var.n1.length];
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
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        mk5 mk5Var = this.b;
        int i2 = mk5Var.p1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paintArr[mk5Var.p1]);
        float f = mk5Var.o1;
        if (f > 0.0f && (i = mk5Var.p1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paintArr[mk5Var.p1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn5.onSizeChanged(int, int, int, int):void");
    }
}
