package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class tvb extends FrameLayout {
    public final vvb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public tvb(vvb vvbVar, View view, boolean z) {
        super(vvbVar.getContext());
        this.a = vvbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, o6f.c(-1.0f, -1));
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
        vvb vvbVar = this.a;
        if (!z && !this.d) {
            if (this.b) {
                float f5 = vvbVar.h;
                float f6 = vvbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, vvbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = vvbVar.h;
            float f8 = vvbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, vvbVar.e);
        } else {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = vvbVar.c;
            float f9 = vvbVar.h;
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
            path = vvbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            float width = getWidth() - f9;
            float height = getHeight();
            if (this.d) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f9, f9, width, (f4 * f9) + height);
            path2 = vvbVar.b;
            path2.addRoundRect(rectF, vvbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = vvbVar.b;
                canvas2.drawPath(path4, vvbVar.d);
            }
            path3 = vvbVar.b;
            canvas2.drawPath(path3, vvbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
