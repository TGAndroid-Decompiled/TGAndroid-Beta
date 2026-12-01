package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class gob extends TextView {
    public final hob a;
    public boolean b;
    public boolean c;

    public gob(hob hobVar, String str) {
        super(hobVar.getContext());
        this.a = hobVar;
        vsb vsbVar = hobVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        xtb.X(this, zsb.G6, vsbVar);
        setTypeface(gl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        hob hobVar = this.a;
        if (!z && !this.c) {
            float f2 = hobVar.h;
            float f3 = hobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, hobVar.d);
            float f4 = hobVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, hobVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = hobVar.c;
            float f5 = hobVar.h;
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
            hob.a(hobVar).rewind();
            RectF rectF = gl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            hob.a(hobVar).addRoundRect(rectF, hobVar.c, Path.Direction.CW);
            canvas2.drawPath(hob.a(hobVar), hobVar.d);
            canvas2.drawPath(hob.a(hobVar), hobVar.e);
        }
        super.onDraw(canvas2);
    }
}
