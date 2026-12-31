package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class lqe extends TextView {
    public static final int d = 0;
    public final mqe a;
    public boolean b;
    public boolean c;

    public lqe(mqe mqeVar, String str) {
        super(mqeVar.getContext());
        this.a = mqeVar;
        wue wueVar = mqeVar.a;
        setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        bwe.X(this, ave.A6, wueVar);
        setTypeface(pm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        mqe mqeVar = this.a;
        if (!z && !this.c) {
            float f2 = mqeVar.h;
            float f3 = mqeVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, mqeVar.d);
            float f4 = mqeVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, mqeVar.e);
        } else {
            canvas2 = canvas;
            float M = pm.M(10.0f);
            float[] fArr = mqeVar.c;
            float f5 = mqeVar.h;
            if (this.b) {
                f = M;
            } else {
                f = 0.0f;
            }
            int i = 1;
            fArr[1] = f;
            fArr[0] = f;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            mqe.a(mqeVar).rewind();
            RectF rectF = pm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            mqe.a(mqeVar).addRoundRect(rectF, mqeVar.c, Path.Direction.CW);
            canvas2.drawPath(mqe.a(mqeVar), mqeVar.d);
            canvas2.drawPath(mqe.a(mqeVar), mqeVar.e);
        }
        super.onDraw(canvas2);
    }
}
