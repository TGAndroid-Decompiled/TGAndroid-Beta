package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class cpb extends FrameLayout {
    public final epb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public cpb(epb epbVar, View view, boolean z) {
        super(epbVar.getContext());
        this.a = epbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        }
        addView(view, sye.c(-1.0f, -1));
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
        epb epbVar = this.a;
        if (!z && !this.d) {
            if (this.b) {
                float f5 = epbVar.h;
                float f6 = epbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, epbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = epbVar.h;
            float f8 = epbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, epbVar.e);
        } else {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = epbVar.c;
            float f9 = epbVar.h;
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
            path = epbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            float width = getWidth() - f9;
            float height = getHeight();
            if (this.d) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f9, f9, width, (f4 * f9) + height);
            path2 = epbVar.b;
            path2.addRoundRect(rectF, epbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = epbVar.b;
                canvas2.drawPath(path4, epbVar.d);
            }
            path3 = epbVar.b;
            canvas2.drawPath(path3, epbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
