package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class hd5 extends TextView {
    public final Paint[] a;
    public final ia5 b;

    public hd5(ia5 ia5Var, Context context) {
        super(context);
        this.b = ia5Var;
        this.a = new Paint[ia5Var.o1.length];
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
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        ia5 ia5Var = this.b;
        int i2 = ia5Var.q1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paintArr[ia5Var.q1]);
        float f = ia5Var.p1;
        if (f > 0.0f && (i = ia5Var.q1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paintArr[ia5Var.q1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd5.onSizeChanged(int, int, int, int):void");
    }
}
