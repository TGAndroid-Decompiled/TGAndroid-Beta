package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class ur4 {
    public final ld2 a;
    public final u51 d;
    public int f;
    public fg0 g;
    public gf6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public ur4(ld2 ld2Var) {
        this.a = ld2Var;
        this.d = new u51(ld2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        fg0 fg0Var = this.g;
        Rect rect = this.c;
        if (fg0Var != null) {
            fg0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        gf6 gf6Var = this.h;
        if (z) {
            if (gf6Var == null) {
                gf6 gf6Var2 = new gf6();
                this.h = gf6Var2;
                gf6Var2.D = true;
            } else if (gf6Var.c() || this.h.d()) {
                gf6 gf6Var3 = this.h;
                gf6Var3.b = -1L;
                gf6Var3.c = -1L;
            }
        } else if (gf6Var != null && !gf6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        gf6 gf6Var4 = this.h;
        if (gf6Var4 != null && !gf6Var4.c()) {
            this.h.l(this.b);
            this.h.g(lvb.p1(0.7f, this.f), lvb.p1(1.3f, this.f), lvb.p1(1.5f, this.f), lvb.p1(2.0f, this.f));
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
        int M2 = pl.M(4.0f) + (((int) lvb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, tla.T0) - 1);
        float min = Math.min(9, tla.T0);
        float min2 = Math.min(3, tla.T0);
        float f2 = -pl.M(a10.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -pl.M(3.0f);
        float M3 = pl.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + pl.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + pl.M(B);
        this.b.rewind();
        if (!z) {
            max = tla.T0 / 2.0f;
        }
        float M4 = pl.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < pl.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > pl.M(f5)) {
            float M5 = pl.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = tg4.A(M3, f3, 0.45f, f3);
                M = pl.M(min) << 1;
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
                float A2 = tg4.A(M3, f3, 0.55f, f3);
                float f7 = A2 - f3;
                rectF.set(f - f7, f3, f, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = pl.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = pl.M(min) << 1;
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
            fg0 fg0Var = this.g;
            if (fg0Var == null) {
                this.g = lvb.f0(i, 2, -1);
            } else {
                lvb.F1(fg0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        fg0 fg0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (fg0Var = this.g) != null) {
            fg0Var.setHotspot(centerX, centerY);
        }
        fg0 fg0Var2 = this.g;
        if (fg0Var2 != null) {
            fg0Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
