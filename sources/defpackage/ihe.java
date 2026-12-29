package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class ihe extends TextView {
    public static final int d = 0;
    public final jhe a;
    public boolean b;
    public boolean c;

    public ihe(jhe jheVar, String str) {
        super(jheVar.getContext());
        this.a = jheVar;
        ule uleVar = jheVar.a;
        setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        ane.X(this, yle.A6, uleVar);
        setTypeface(nm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        jhe jheVar = this.a;
        if (!z && !this.c) {
            float f2 = jheVar.h;
            float f3 = jheVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, jheVar.d);
            float f4 = jheVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, jheVar.e);
        } else {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = jheVar.c;
            float f5 = jheVar.h;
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
            jhe.a(jheVar).rewind();
            RectF rectF = nm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            jhe.a(jheVar).addRoundRect(rectF, jheVar.c, Path.Direction.CW);
            canvas2.drawPath(jhe.a(jheVar), jheVar.d);
            canvas2.drawPath(jhe.a(jheVar), jheVar.e);
        }
        super.onDraw(canvas2);
    }
}
