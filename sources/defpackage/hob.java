package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class hob extends FrameLayout {
    public final kob a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public hob(kob kobVar, View view, boolean z) {
        super(kobVar.getContext());
        this.d = false;
        this.e = true;
        this.a = kobVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        }
        addView(view, uxe.c(-1.0f, -1));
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
        kob kobVar = this.a;
        if (!z && !this.c) {
            float f5 = kobVar.h;
            float f6 = kobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, kobVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = kobVar.c;
            float f7 = kobVar.h;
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
            path = kobVar.b;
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
                rectF.right += kobVar.f;
            }
            path2 = kobVar.b;
            path2.addRoundRect(rectF, kobVar.c, Path.Direction.CW);
            path3 = kobVar.b;
            canvas2.drawPath(path3, kobVar.e);
        }
        super.onDraw(canvas2);
    }
}
