package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class otb extends TextView {
    public final ptb a;
    public boolean b;
    public boolean c;

    public otb(ptb ptbVar, String str) {
        super(ptbVar.getContext());
        this.a = ptbVar;
        cyb cybVar = ptbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        izb.X(this, gyb.A6, cybVar);
        setTypeface(bm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        ptb ptbVar = this.a;
        if (!z && !this.c) {
            float f2 = ptbVar.h;
            float f3 = ptbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, ptbVar.d);
            float f4 = ptbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, ptbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ptbVar.c;
            float f5 = ptbVar.h;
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
            ptb.a(ptbVar).rewind();
            RectF rectF = bm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            ptb.a(ptbVar).addRoundRect(rectF, ptbVar.c, Path.Direction.CW);
            canvas2.drawPath(ptb.a(ptbVar), ptbVar.d);
            canvas2.drawPath(ptb.a(ptbVar), ptbVar.e);
        }
        super.onDraw(canvas2);
    }
}
