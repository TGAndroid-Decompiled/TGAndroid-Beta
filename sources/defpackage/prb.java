package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class prb extends TextView {
    public final qrb a;
    public boolean b;
    public boolean c;

    public prb(qrb qrbVar, String str) {
        super(qrbVar.getContext());
        this.a = qrbVar;
        ewb ewbVar = qrbVar.a;
        setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        hxb.X(this, jwb.G6, ewbVar);
        setTypeface(am.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        qrb qrbVar = this.a;
        if (!z && !this.c) {
            float f2 = qrbVar.h;
            float f3 = qrbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, qrbVar.d);
            float f4 = qrbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, qrbVar.e);
        } else {
            canvas2 = canvas;
            float M = am.M(10.0f);
            float[] fArr = qrbVar.c;
            float f5 = qrbVar.h;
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
            qrb.a(qrbVar).rewind();
            RectF rectF = am.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            qrb.a(qrbVar).addRoundRect(rectF, qrbVar.c, Path.Direction.CW);
            canvas2.drawPath(qrb.a(qrbVar), qrbVar.d);
            canvas2.drawPath(qrb.a(qrbVar), qrbVar.e);
        }
        super.onDraw(canvas2);
    }
}
