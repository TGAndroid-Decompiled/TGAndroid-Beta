package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
public final class sn5 extends TextView {
    public final Paint[] a;
    public final vk5 b;

    public sn5(vk5 vk5Var, Context context) {
        super(context);
        this.b = vk5Var;
        this.a = new Paint[vk5Var.n1.length];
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
        vk5 vk5Var = this.b;
        int i2 = vk5Var.p1;
        Paint[] paintArr = this.a;
        paintArr[i2].setAlpha(255);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paintArr[vk5Var.p1]);
        float f = vk5Var.o1;
        if (f > 0.0f && (i = vk5Var.p1 + 1) < paintArr.length) {
            paintArr[i].setAlpha((int) (f * 255.0f));
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paintArr[vk5Var.p1 + 1]);
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onSizeChanged(int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn5.onSizeChanged(int, int, int, int):void");
    }
}
