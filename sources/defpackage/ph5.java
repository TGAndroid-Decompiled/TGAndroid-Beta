package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class ph5 extends TextView {
    public final Paint[] a;
    public final re5 b;

    public ph5(re5 re5Var, Context context) {
        super(context);
        this.b = re5Var;
        this.a = new Paint[re5Var.k1.length];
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
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        re5 re5Var = this.b;
        int i2 = re5Var.m1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paintArr[re5Var.m1]);
        float f = re5Var.l1;
        if (f > 0.0f && (i = re5Var.m1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paintArr[re5Var.m1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph5.onSizeChanged(int, int, int, int):void");
    }
}
