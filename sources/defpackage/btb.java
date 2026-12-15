package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class btb extends TextView {
    public final ctb a;
    public boolean b;
    public boolean c;

    public btb(ctb ctbVar, String str) {
        super(ctbVar.getContext());
        this.a = ctbVar;
        rxb rxbVar = ctbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        xyb.X(this, vxb.A6, rxbVar);
        setTypeface(bm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        ctb ctbVar = this.a;
        if (!z && !this.c) {
            float f2 = ctbVar.h;
            float f3 = ctbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, ctbVar.d);
            float f4 = ctbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, ctbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ctbVar.c;
            float f5 = ctbVar.h;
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
            ctb.a(ctbVar).rewind();
            RectF rectF = bm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            ctb.a(ctbVar).addRoundRect(rectF, ctbVar.c, Path.Direction.CW);
            canvas2.drawPath(ctb.a(ctbVar), ctbVar.d);
            canvas2.drawPath(ctb.a(ctbVar), ctbVar.e);
        }
        super.onDraw(canvas2);
    }
}
