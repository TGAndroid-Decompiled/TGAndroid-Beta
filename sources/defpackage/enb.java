package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class enb extends TextView {
    public final fnb a;
    public boolean b;
    public boolean c;

    public enb(fnb fnbVar, String str) {
        super(fnbVar.getContext());
        this.a = fnbVar;
        trb trbVar = fnbVar.a;
        setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        vsb.X(this, xrb.G6, trbVar);
        setTypeface(hl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        fnb fnbVar = this.a;
        if (!z && !this.c) {
            float f2 = fnbVar.h;
            float f3 = fnbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, fnbVar.d);
            float f4 = fnbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, fnbVar.e);
        } else {
            canvas2 = canvas;
            float M = hl.M(10.0f);
            float[] fArr = fnbVar.c;
            float f5 = fnbVar.h;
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
            fnb.a(fnbVar).rewind();
            RectF rectF = hl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            fnb.a(fnbVar).addRoundRect(rectF, fnbVar.c, Path.Direction.CW);
            canvas2.drawPath(fnb.a(fnbVar), fnbVar.d);
            canvas2.drawPath(fnb.a(fnbVar), fnbVar.e);
        }
        super.onDraw(canvas2);
    }
}
