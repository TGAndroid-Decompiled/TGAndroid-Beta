package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class mee extends TextView {
    public static final int d = 0;
    public final nee a;
    public boolean b;
    public boolean c;

    public mee(nee neeVar, String str) {
        super(neeVar.getContext());
        this.a = neeVar;
        wie wieVar = neeVar.a;
        setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        cke.X(this, aje.A6, wieVar);
        setTypeface(nm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        nee neeVar = this.a;
        if (!z && !this.c) {
            float f2 = neeVar.h;
            float f3 = neeVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, neeVar.d);
            float f4 = neeVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, neeVar.e);
        } else {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = neeVar.c;
            float f5 = neeVar.h;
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
            nee.a(neeVar).rewind();
            RectF rectF = nm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            nee.a(neeVar).addRoundRect(rectF, neeVar.c, Path.Direction.CW);
            canvas2.drawPath(nee.a(neeVar), neeVar.d);
            canvas2.drawPath(nee.a(neeVar), neeVar.e);
        }
        super.onDraw(canvas2);
    }
}
