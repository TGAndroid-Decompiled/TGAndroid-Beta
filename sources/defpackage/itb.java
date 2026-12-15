package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class itb extends TextView {
    public final jtb a;
    public boolean b;
    public boolean c;

    public itb(jtb jtbVar, String str) {
        super(jtbVar.getContext());
        this.a = jtbVar;
        yxb yxbVar = jtbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        ezb.X(this, cyb.A6, yxbVar);
        setTypeface(bm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        jtb jtbVar = this.a;
        if (!z && !this.c) {
            float f2 = jtbVar.h;
            float f3 = jtbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, jtbVar.d);
            float f4 = jtbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, jtbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = jtbVar.c;
            float f5 = jtbVar.h;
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
            jtb.a(jtbVar).rewind();
            RectF rectF = bm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            jtb.a(jtbVar).addRoundRect(rectF, jtbVar.c, Path.Direction.CW);
            canvas2.drawPath(jtb.a(jtbVar), jtbVar.d);
            canvas2.drawPath(jtb.a(jtbVar), jtbVar.e);
        }
        super.onDraw(canvas2);
    }
}
