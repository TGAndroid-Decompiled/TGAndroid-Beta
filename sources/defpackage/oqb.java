package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class oqb extends FrameLayout {
    public final rqb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public oqb(rqb rqbVar, View view, boolean z) {
        super(rqbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = rqbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        }
        addView(view, j0f.c(-1.0f, -1));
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
        rqb rqbVar = this.a;
        if (!z && !this.c) {
            float f5 = rqbVar.h;
            float f6 = rqbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, rqbVar.e);
        } else {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = rqbVar.c;
            float f7 = rqbVar.h;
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
            path = rqbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            float width = getWidth() - f7;
            float height = getHeight();
            if (this.c) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f7, f7, width, (f4 * f7) + height);
            if (!this.e) {
                rectF.right += rqbVar.f;
            }
            path2 = rqbVar.b;
            path2.addRoundRect(rectF, rqbVar.c, Path.Direction.CW);
            path3 = rqbVar.b;
            canvas2.drawPath(path3, rqbVar.e);
        }
        super.onDraw(canvas2);
    }
}
