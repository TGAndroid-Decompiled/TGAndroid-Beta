package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class qqb extends TextView {
    public final rqb a;
    public boolean b;
    public boolean c;

    public qqb(rqb rqbVar, String str) {
        super(rqbVar.getContext());
        this.a = rqbVar;
        hvb hvbVar = rqbVar.a;
        setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        jwb.X(this, lvb.G6, hvbVar);
        setTypeface(pl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        rqb rqbVar = this.a;
        if (!z && !this.c) {
            float f2 = rqbVar.h;
            float f3 = rqbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, rqbVar.d);
            float f4 = rqbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, rqbVar.e);
        } else {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = rqbVar.c;
            float f5 = rqbVar.h;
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
            rqb.a(rqbVar).rewind();
            RectF rectF = pl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            rqb.a(rqbVar).addRoundRect(rectF, rqbVar.c, Path.Direction.CW);
            canvas2.drawPath(rqb.a(rqbVar), rqbVar.d);
            canvas2.drawPath(rqb.a(rqbVar), rqbVar.e);
        }
        super.onDraw(canvas2);
    }
}
