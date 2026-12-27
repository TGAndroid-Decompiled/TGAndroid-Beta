package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class vmd extends TextView {
    public static final int d = 0;
    public final wmd a;
    public boolean b;
    public boolean c;

    public vmd(wmd wmdVar, String str) {
        super(wmdVar.getContext());
        this.a = wmdVar;
        krd krdVar = wmdVar.a;
        setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        qsd.X(this, ord.A6, krdVar);
        setTypeface(an.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        wmd wmdVar = this.a;
        if (!z && !this.c) {
            float f2 = wmdVar.h;
            float f3 = wmdVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, wmdVar.d);
            float f4 = wmdVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, wmdVar.e);
        } else {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = wmdVar.c;
            float f5 = wmdVar.h;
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
            wmd.a(wmdVar).rewind();
            RectF rectF = an.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            wmd.a(wmdVar).addRoundRect(rectF, wmdVar.c, Path.Direction.CW);
            canvas2.drawPath(wmd.a(wmdVar), wmdVar.d);
            canvas2.drawPath(wmd.a(wmdVar), wmdVar.e);
        }
        super.onDraw(canvas2);
    }
}
