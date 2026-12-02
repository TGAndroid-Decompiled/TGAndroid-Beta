package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class lr4 {
    public final ld2 a;
    public final t51 d;
    public int f;
    public eg0 g;
    public ve6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public lr4(ld2 ld2Var) {
        this.a = ld2Var;
        this.d = new t51(ld2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        eg0 eg0Var = this.g;
        Rect rect = this.c;
        if (eg0Var != null) {
            eg0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        ve6 ve6Var = this.h;
        if (z) {
            if (ve6Var == null) {
                ve6 ve6Var2 = new ve6();
                this.h = ve6Var2;
                ve6Var2.D = true;
            } else if (ve6Var.c() || this.h.d()) {
                ve6 ve6Var3 = this.h;
                ve6Var3.b = -1L;
                ve6Var3.c = -1L;
            }
        } else if (ve6Var != null && !ve6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        ve6 ve6Var4 = this.h;
        if (ve6Var4 != null && !ve6Var4.c()) {
            this.h.l(this.b);
            this.h.g(xtb.p1(0.7f, this.f), xtb.p1(1.3f, this.f), xtb.p1(1.5f, this.f), xtb.p1(2.0f, this.f));
            this.h.setBounds(rect);
            canvas.save();
            this.h.draw(canvas);
            canvas.restore();
            this.a.invalidate();
        }
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float B;
        float f;
        float M;
        int M2 = ol.M(4.0f) + (((int) xtb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, mka.T0) - 1);
        float min = Math.min(9, mka.T0);
        float min2 = Math.min(3, mka.T0);
        float f2 = -ol.M(z00.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -ol.M(3.0f);
        float M3 = ol.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + ol.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + ol.M(B);
        this.b.rewind();
        if (!z) {
            max = mka.T0 / 2.0f;
        }
        float M4 = ol.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < ol.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > ol.M(f5)) {
            float M5 = ol.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = jg4.A(M3, f3, 0.45f, f3);
                M = ol.M(min) << 1;
                rectF.set(f - M, f3, f, f3 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, A - M5, M5 + lineWidth, A);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f6 = lineWidth2 - (M3 - A);
                rectF.set(f6, A, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f6, A, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float A2 = jg4.A(M3, f3, 0.55f, f3);
                float f7 = A2 - f3;
                rectF.set(f - f7, f3, f, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = ol.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = ol.M(min) << 1;
            float f8 = f - M;
            rectF.set(f8, f3, f, f3 + M);
            this.b.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(f8, M3 - M, f, M3);
            this.b.arcTo(rectF, 0.0f, 90.0f);
        }
        rectF.set(f2, M3 - M, M + f2, M3);
        this.b.arcTo(rectF, 90.0f, 90.0f);
        this.b.close();
        this.c.set((int) f2, (int) f3, (int) Math.max(lineWidth, lineWidth2), (int) M3);
    }

    public final void c(int i) {
        if (this.f != i) {
            eg0 eg0Var = this.g;
            if (eg0Var == null) {
                this.g = xtb.f0(i, 2, -1);
            } else {
                xtb.F1(eg0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        eg0 eg0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (eg0Var = this.g) != null) {
            eg0Var.setHotspot(centerX, centerY);
        }
        eg0 eg0Var2 = this.g;
        if (eg0Var2 != null) {
            eg0Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
