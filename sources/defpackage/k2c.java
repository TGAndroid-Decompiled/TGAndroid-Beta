package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class k2c extends TextView {
    public static final int d = 0;
    public final l2c a;
    public boolean b;
    public boolean c;

    public k2c(l2c l2cVar, String str) {
        super(l2cVar.getContext());
        this.a = l2cVar;
        z6c z6cVar = l2cVar.a;
        setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        f8c.X(this, d7c.A6, z6cVar);
        setTypeface(cn.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        l2c l2cVar = this.a;
        if (!z && !this.c) {
            float f2 = l2cVar.h;
            float f3 = l2cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, l2cVar.d);
            float f4 = l2cVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, l2cVar.e);
        } else {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = l2cVar.c;
            float f5 = l2cVar.h;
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
            l2c.a(l2cVar).rewind();
            RectF rectF = cn.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            l2c.a(l2cVar).addRoundRect(rectF, l2cVar.c, Path.Direction.CW);
            canvas2.drawPath(l2c.a(l2cVar), l2cVar.d);
            canvas2.drawPath(l2c.a(l2cVar), l2cVar.e);
        }
        super.onDraw(canvas2);
    }
}
