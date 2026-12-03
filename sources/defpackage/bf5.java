package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class bf5 extends TextView {
    public final Paint[] a;
    public final bc5 b;

    public bf5(bc5 bc5Var, Context context) {
        super(context);
        this.b = bc5Var;
        this.a = new Paint[bc5Var.k1.length];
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
        bc5 bc5Var = this.b;
        int i2 = bc5Var.m1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paintArr[bc5Var.m1]);
        float f = bc5Var.l1;
        if (f > 0.0f && (i = bc5Var.m1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paintArr[bc5Var.m1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf5.onSizeChanged(int, int, int, int):void");
    }
}
