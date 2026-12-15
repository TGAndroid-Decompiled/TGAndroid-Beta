package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class mtb extends FrameLayout {
    public final ptb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public mtb(ptb ptbVar, View view, boolean z) {
        super(ptbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = ptbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, l3f.c(-1.0f, -1));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        Path path;
        float f4;
        Path path2;
        Path path3;
        boolean z = this.b;
        ptb ptbVar = this.a;
        if (!z && !this.c) {
            float f5 = ptbVar.h;
            float f6 = ptbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, ptbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ptbVar.c;
            float f7 = ptbVar.h;
            boolean z2 = this.b;
            if (z2 && this.d) {
                f = M;
            } else {
                f = 0.0f;
            }
            fArr[1] = f;
            fArr[0] = f;
            if (z2 && this.e) {
                f2 = M;
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            boolean z3 = this.c;
            if (z3 && this.e) {
                f3 = M;
            } else {
                f3 = 0.0f;
            }
            fArr[5] = f3;
            fArr[4] = f3;
            if (!z3 || !this.d) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = ptbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            float width = getWidth() - f7;
            float height = getHeight();
            if (this.c) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f7, f7, width, (f4 * f7) + height);
            if (!this.e) {
                rectF.right += ptbVar.f;
            }
            path2 = ptbVar.b;
            path2.addRoundRect(rectF, ptbVar.c, Path.Direction.CW);
            path3 = ptbVar.b;
            canvas2.drawPath(path3, ptbVar.e);
        }
        super.onDraw(canvas2);
    }
}
