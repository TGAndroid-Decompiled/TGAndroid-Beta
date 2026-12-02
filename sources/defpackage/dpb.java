package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class dpb extends TextView {
    public final epb a;
    public boolean b;
    public boolean c;

    public dpb(epb epbVar, String str) {
        super(epbVar.getContext());
        this.a = epbVar;
        stb stbVar = epbVar.a;
        setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        vub.X(this, xtb.G6, stbVar);
        setTypeface(ol.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        epb epbVar = this.a;
        if (!z && !this.c) {
            float f2 = epbVar.h;
            float f3 = epbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, epbVar.d);
            float f4 = epbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, epbVar.e);
        } else {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = epbVar.c;
            float f5 = epbVar.h;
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
            epb.a(epbVar).rewind();
            RectF rectF = ol.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            epb.a(epbVar).addRoundRect(rectF, epbVar.c, Path.Direction.CW);
            canvas2.drawPath(epb.a(epbVar), epbVar.d);
            canvas2.drawPath(epb.a(epbVar), epbVar.e);
        }
        super.onDraw(canvas2);
    }
}
