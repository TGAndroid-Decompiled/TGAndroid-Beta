package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class ulb extends FrameLayout {
    public final xlb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public ulb(xlb xlbVar, View view, boolean z) {
        super(xlbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = xlbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        }
        addView(view, que.c(-1.0f, -1));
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
        xlb xlbVar = this.a;
        if (!z && !this.c) {
            float f5 = xlbVar.h;
            float f6 = xlbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, xlbVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = xlbVar.c;
            float f7 = xlbVar.h;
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
            path = xlbVar.b;
            path.rewind();
            RectF rectF = gl.P;
            float width = getWidth() - f7;
            float height = getHeight();
            if (this.c) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f7, f7, width, (f4 * f7) + height);
            if (!this.e) {
                rectF.right += xlbVar.f;
            }
            path2 = xlbVar.b;
            path2.addRoundRect(rectF, xlbVar.c, Path.Direction.CW);
            path3 = xlbVar.b;
            canvas2.drawPath(path3, xlbVar.e);
        }
        super.onDraw(canvas2);
    }
}
