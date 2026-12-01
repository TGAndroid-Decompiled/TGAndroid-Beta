package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class kob extends TextView {
    public final lob a;
    public boolean b;
    public boolean c;

    public kob(lob lobVar, String str) {
        super(lobVar.getContext());
        this.a = lobVar;
        atb atbVar = lobVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        cub.X(this, etb.G6, atbVar);
        setTypeface(gl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        lob lobVar = this.a;
        if (!z && !this.c) {
            float f2 = lobVar.h;
            float f3 = lobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, lobVar.d);
            float f4 = lobVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, lobVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = lobVar.c;
            float f5 = lobVar.h;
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
            lob.a(lobVar).rewind();
            RectF rectF = gl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            lob.a(lobVar).addRoundRect(rectF, lobVar.c, Path.Direction.CW);
            canvas2.drawPath(lob.a(lobVar), lobVar.d);
            canvas2.drawPath(lob.a(lobVar), lobVar.e);
        }
        super.onDraw(canvas2);
    }
}
