package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class p1c extends TextView {
    public final q1c a;
    public boolean b;
    public boolean c;

    public p1c(q1c q1cVar, String str) {
        super(q1cVar.getContext());
        this.a = q1cVar;
        f6c f6cVar = q1cVar.a;
        setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        m7c.X(this, j6c.A6, f6cVar);
        setTypeface(cm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        q1c q1cVar = this.a;
        if (!z && !this.c) {
            float f2 = q1cVar.h;
            float f3 = q1cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, q1cVar.d);
            float f4 = q1cVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, q1cVar.e);
        } else {
            canvas2 = canvas;
            float M = cm.M(10.0f);
            float[] fArr = q1cVar.c;
            float f5 = q1cVar.h;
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
            q1c.a(q1cVar).rewind();
            RectF rectF = cm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            q1c.a(q1cVar).addRoundRect(rectF, q1cVar.c, Path.Direction.CW);
            canvas2.drawPath(q1c.a(q1cVar), q1cVar.d);
            canvas2.drawPath(q1c.a(q1cVar), q1cVar.e);
        }
        super.onDraw(canvas2);
    }
}
