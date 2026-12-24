package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class q3c extends TextView {
    public final r3c a;
    public boolean b;
    public boolean c;

    public q3c(r3c r3cVar, String str) {
        super(r3cVar.getContext());
        this.a = r3cVar;
        h8c h8cVar = r3cVar.a;
        setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        n9c.X(this, l8c.A6, h8cVar);
        setTypeface(cn.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        r3c r3cVar = this.a;
        if (!z && !this.c) {
            float f2 = r3cVar.h;
            float f3 = r3cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, r3cVar.d);
            float f4 = r3cVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, r3cVar.e);
        } else {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = r3cVar.c;
            float f5 = r3cVar.h;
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
            r3c.a(r3cVar).rewind();
            RectF rectF = cn.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            r3c.a(r3cVar).addRoundRect(rectF, r3cVar.c, Path.Direction.CW);
            canvas2.drawPath(r3c.a(r3cVar), r3cVar.d);
            canvas2.drawPath(r3c.a(r3cVar), r3cVar.e);
        }
        super.onDraw(canvas2);
    }
}
