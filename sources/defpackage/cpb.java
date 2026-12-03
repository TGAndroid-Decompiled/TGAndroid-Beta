package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class cpb extends TextView {
    public final dpb a;
    public boolean b;
    public boolean c;

    public cpb(dpb dpbVar, String str) {
        super(dpbVar.getContext());
        this.a = dpbVar;
        rtb rtbVar = dpbVar.a;
        setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        uub.X(this, wtb.G6, rtbVar);
        setTypeface(ol.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        dpb dpbVar = this.a;
        if (!z && !this.c) {
            float f2 = dpbVar.h;
            float f3 = dpbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, dpbVar.d);
            float f4 = dpbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, dpbVar.e);
        } else {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = dpbVar.c;
            float f5 = dpbVar.h;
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
            dpb.a(dpbVar).rewind();
            RectF rectF = ol.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            dpb.a(dpbVar).addRoundRect(rectF, dpbVar.c, Path.Direction.CW);
            canvas2.drawPath(dpb.a(dpbVar), dpbVar.d);
            canvas2.drawPath(dpb.a(dpbVar), dpbVar.e);
        }
        super.onDraw(canvas2);
    }
}
