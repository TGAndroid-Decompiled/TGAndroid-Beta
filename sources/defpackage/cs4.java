package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class cs4 {
    public final vd2 a;
    public final e61 d;
    public int f;
    public pg0 g;
    public qg6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public cs4(vd2 vd2Var) {
        this.a = vd2Var;
        this.d = new e61(vd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        pg0 pg0Var = this.g;
        Rect rect = this.c;
        if (pg0Var != null) {
            pg0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        qg6 qg6Var = this.h;
        if (z) {
            if (qg6Var == null) {
                qg6 qg6Var2 = new qg6();
                this.h = qg6Var2;
                qg6Var2.D = true;
            } else if (qg6Var.c() || this.h.d()) {
                qg6 qg6Var3 = this.h;
                qg6Var3.b = -1L;
                qg6Var3.c = -1L;
            }
        } else if (qg6Var != null && !qg6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        qg6 qg6Var4 = this.h;
        if (qg6Var4 != null && !qg6Var4.c()) {
            this.h.l(this.b);
            this.h.g(nwb.r1(0.7f, this.f), nwb.r1(1.3f, this.f), nwb.r1(1.5f, this.f), nwb.r1(2.0f, this.f));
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
        int M2 = bm.M(4.0f) + (((int) nwb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, bna.T0) - 1);
        float min = Math.min(9, bna.T0);
        float min2 = Math.min(3, bna.T0);
        float f2 = -bm.M(k10.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -bm.M(3.0f);
        float M3 = bm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + bm.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + bm.M(B);
        this.b.rewind();
        if (!z) {
            max = bna.T0 / 2.0f;
        }
        float M4 = bm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < bm.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > bm.M(f5)) {
            float M5 = bm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = bh4.A(M3, f3, 0.45f, f3);
                M = bm.M(min) << 1;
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
                float A2 = bh4.A(M3, f3, 0.55f, f3);
                float f7 = A2 - f3;
                rectF.set(f - f7, f3, f, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = bm.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = bm.M(min) << 1;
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
            pg0 pg0Var = this.g;
            if (pg0Var == null) {
                this.g = nwb.f0(i, 2, -1);
            } else {
                nwb.H1(pg0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        pg0 pg0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (pg0Var = this.g) != null) {
            pg0Var.setHotspot(centerX, centerY);
        }
        pg0 pg0Var2 = this.g;
        if (pg0Var2 != null) {
            pg0Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
