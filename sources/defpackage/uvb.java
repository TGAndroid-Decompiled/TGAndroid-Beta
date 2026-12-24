package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class uvb extends TextView {
    public final vvb a;
    public boolean b;
    public boolean c;

    public uvb(vvb vvbVar, String str) {
        super(vvbVar.getContext());
        this.a = vvbVar;
        k0c k0cVar = vvbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        r1c.X(this, p0c.A6, k0cVar);
        setTypeface(bm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        vvb vvbVar = this.a;
        if (!z && !this.c) {
            float f2 = vvbVar.h;
            float f3 = vvbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, vvbVar.d);
            float f4 = vvbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, vvbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = vvbVar.c;
            float f5 = vvbVar.h;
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
            vvb.a(vvbVar).rewind();
            RectF rectF = bm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            vvb.a(vvbVar).addRoundRect(rectF, vvbVar.c, Path.Direction.CW);
            canvas2.drawPath(vvb.a(vvbVar), vvbVar.d);
            canvas2.drawPath(vvb.a(vvbVar), vvbVar.e);
        }
        super.onDraw(canvas2);
    }
}
