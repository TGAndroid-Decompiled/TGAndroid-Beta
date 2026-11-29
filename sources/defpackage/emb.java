package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class emb extends FrameLayout {
    public final hmb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public emb(hmb hmbVar, View view, boolean z) {
        super(hmbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = hmbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        }
        addView(view, dve.c(-1.0f, -1));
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
        hmb hmbVar = this.a;
        if (!z && !this.c) {
            float f5 = hmbVar.h;
            float f6 = hmbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, hmbVar.e);
        } else {
            canvas2 = canvas;
            float L = hm.L(10.0f);
            float[] fArr = hmbVar.c;
            float f7 = hmbVar.h;
            boolean z2 = this.b;
            if (z2 && this.d) {
                f = L;
            } else {
                f = 0.0f;
            }
            fArr[1] = f;
            fArr[0] = f;
            if (z2 && this.e) {
                f2 = L;
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            boolean z3 = this.c;
            if (z3 && this.e) {
                f3 = L;
            } else {
                f3 = 0.0f;
            }
            fArr[5] = f3;
            fArr[4] = f3;
            if (!z3 || !this.d) {
                L = 0.0f;
            }
            fArr[7] = L;
            fArr[6] = L;
            path = hmbVar.b;
            path.rewind();
            RectF rectF = hm.P;
            float width = getWidth() - f7;
            float height = getHeight();
            if (this.c) {
                f4 = -1.0f;
            } else {
                f4 = 1.0f;
            }
            rectF.set(f7, f7, width, (f4 * f7) + height);
            if (!this.e) {
                rectF.right += hmbVar.f;
            }
            path2 = hmbVar.b;
            path2.addRoundRect(rectF, hmbVar.c, Path.Direction.CW);
            path3 = hmbVar.b;
            canvas2.drawPath(path3, hmbVar.e);
        }
        super.onDraw(canvas2);
    }
}
