package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class orb extends FrameLayout {
    public final qrb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public orb(qrb qrbVar, View view, boolean z) {
        super(qrbVar.getContext());
        this.a = qrbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        }
        addView(view, b1f.c(-1.0f, -1));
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
        qrb qrbVar = this.a;
        if (!z && !this.d) {
            if (this.b) {
                float f5 = qrbVar.h;
                float f6 = qrbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, qrbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = qrbVar.h;
            float f8 = qrbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, qrbVar.e);
        } else {
            canvas2 = canvas;
            float M = am.M(10.0f);
            float[] fArr = qrbVar.c;
            float f9 = qrbVar.h;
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
            path = qrbVar.b;
            path.rewind();
            RectF rectF = am.P;
            float width = getWidth() - f9;
            float height = getHeight();
            if (this.d) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f9, f9, width, (f4 * f9) + height);
            path2 = qrbVar.b;
            path2.addRoundRect(rectF, qrbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = qrbVar.b;
                canvas2.drawPath(path4, qrbVar.d);
            }
            path3 = qrbVar.b;
            canvas2.drawPath(path3, qrbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
