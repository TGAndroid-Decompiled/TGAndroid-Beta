package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class job extends TextView {
    public final kob a;
    public boolean b;
    public boolean c;

    public job(kob kobVar, String str) {
        super(kobVar.getContext());
        this.a = kobVar;
        ysb ysbVar = kobVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        aub.X(this, ctb.G6, ysbVar);
        setTypeface(gl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        kob kobVar = this.a;
        if (!z && !this.c) {
            float f2 = kobVar.h;
            float f3 = kobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, kobVar.d);
            float f4 = kobVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, kobVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = kobVar.c;
            float f5 = kobVar.h;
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
            kob.a(kobVar).rewind();
            RectF rectF = gl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            kob.a(kobVar).addRoundRect(rectF, kobVar.c, Path.Direction.CW);
            canvas2.drawPath(kob.a(kobVar), kobVar.d);
            canvas2.drawPath(kob.a(kobVar), kobVar.e);
        }
        super.onDraw(canvas2);
    }
}
