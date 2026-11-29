package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class gmb extends TextView {
    public final hmb a;
    public boolean b;
    public boolean c;

    public gmb(hmb hmbVar, String str) {
        super(hmbVar.getContext());
        this.a = hmbVar;
        wqb wqbVar = hmbVar.a;
        setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        asb.X(this, brb.G6, wqbVar);
        setTypeface(hm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        hmb hmbVar = this.a;
        if (!z && !this.c) {
            float f2 = hmbVar.h;
            float f3 = hmbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, hmbVar.d);
            float f4 = hmbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, hmbVar.e);
        } else {
            canvas2 = canvas;
            float L = hm.L(10.0f);
            float[] fArr = hmbVar.c;
            float f5 = hmbVar.h;
            if (this.b) {
                f = L;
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
                L = 0.0f;
            }
            fArr[7] = L;
            fArr[6] = L;
            hmb.a(hmbVar).rewind();
            RectF rectF = hm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            hmb.a(hmbVar).addRoundRect(rectF, hmbVar.c, Path.Direction.CW);
            canvas2.drawPath(hmb.a(hmbVar), hmbVar.d);
            canvas2.drawPath(hmb.a(hmbVar), hmbVar.e);
        }
        super.onDraw(canvas2);
    }
}
