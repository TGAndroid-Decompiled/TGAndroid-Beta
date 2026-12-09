package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class trb extends TextView {
    public final urb a;
    public boolean b;
    public boolean c;

    public trb(urb urbVar, String str) {
        super(urbVar.getContext());
        this.a = urbVar;
        iwb iwbVar = urbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        lxb.X(this, nwb.G6, iwbVar);
        setTypeface(bm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        urb urbVar = this.a;
        if (!z && !this.c) {
            float f2 = urbVar.h;
            float f3 = urbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, urbVar.d);
            float f4 = urbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, urbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = urbVar.c;
            float f5 = urbVar.h;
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
            urb.a(urbVar).rewind();
            RectF rectF = bm.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            urb.a(urbVar).addRoundRect(rectF, urbVar.c, Path.Direction.CW);
            canvas2.drawPath(urb.a(urbVar), urbVar.d);
            canvas2.drawPath(urb.a(urbVar), urbVar.e);
        }
        super.onDraw(canvas2);
    }
}
