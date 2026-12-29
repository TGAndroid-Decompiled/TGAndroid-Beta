package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class hhe extends FrameLayout {
    public final jhe a;
    public boolean b;
    public boolean c;
    public boolean d;

    public hhe(jhe jheVar, View view, boolean z) {
        super(jheVar.getContext());
        this.a = jheVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        }
        addView(view, euh.c(-1.0f, -1));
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
        Path path4;
        boolean z = this.c;
        jhe jheVar = this.a;
        if (!z && !this.d) {
            if (this.b) {
                float f5 = jheVar.h;
                float f6 = jheVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, jheVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = jheVar.h;
            float f8 = jheVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, jheVar.e);
        } else {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = jheVar.c;
            float f9 = jheVar.h;
            boolean z2 = this.c;
            if (z2) {
                f = M;
            } else {
                f = 0.0f;
            }
            fArr[1] = f;
            fArr[0] = f;
            if (z2) {
                f2 = M;
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            boolean z3 = this.d;
            if (z3) {
                f3 = M;
            } else {
                f3 = 0.0f;
            }
            fArr[5] = f3;
            fArr[4] = f3;
            if (!z3) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = jheVar.b;
            path.rewind();
            RectF rectF = nm.P;
            float width = getWidth() - f9;
            float height = getHeight();
            if (this.d) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f9, f9, width, (f4 * f9) + height);
            path2 = jheVar.b;
            path2.addRoundRect(rectF, jheVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = jheVar.b;
                canvas2.drawPath(path4, jheVar.d);
            }
            path3 = jheVar.b;
            canvas2.drawPath(path3, jheVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
