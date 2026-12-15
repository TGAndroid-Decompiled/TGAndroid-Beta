package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class qs4 {
    public final yd2 a;
    public final e61 d;
    public int f;
    public xv9 g;
    public oh6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public qs4(yd2 yd2Var) {
        this.a = yd2Var;
        this.d = new e61(yd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        xv9 xv9Var = this.g;
        Rect rect = this.c;
        if (xv9Var != null) {
            xv9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        oh6 oh6Var = this.h;
        if (z) {
            if (oh6Var == null) {
                oh6 oh6Var2 = new oh6();
                this.h = oh6Var2;
                oh6Var2.D = true;
            } else if (oh6Var.c() || this.h.d()) {
                oh6 oh6Var3 = this.h;
                oh6Var3.b = -1L;
                oh6Var3.c = -1L;
            }
        } else if (oh6Var != null && !oh6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        oh6 oh6Var4 = this.h;
        if (oh6Var4 != null && !oh6Var4.c()) {
            this.h.m(this.b);
            this.h.h(eyb.p1(0.7f, this.f), eyb.p1(1.3f, this.f), eyb.p1(1.5f, this.f), eyb.p1(2.0f, this.f));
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
        int M2 = bm.M(4.0f) + (((int) eyb.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, hoa.U0) - 1);
        float min = Math.min(9, hoa.U0);
        float min2 = Math.min(3, hoa.U0);
        float f2 = -bm.M(o40.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -bm.M(3.0f);
        float M3 = bm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + bm.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + bm.M(B);
        this.b.rewind();
        if (!z) {
            max = hoa.U0 / 2.0f;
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
                float z2 = jo4.z(M3, f3, 0.45f, f3);
                M = bm.M(min) << 1;
                rectF.set(f - M, f3, f, f3 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, z2 - M5, M5 + lineWidth, z2);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f6 = lineWidth2 - (M3 - z2);
                rectF.set(f6, z2, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f6, z2, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float z3 = jo4.z(M3, f3, 0.55f, f3);
                float f7 = z3 - f3;
                rectF.set(f - f7, f3, f, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = bm.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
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
            xv9 xv9Var = this.g;
            if (xv9Var == null) {
                this.g = eyb.c0(i, 2, -1);
            } else {
                eyb.F1(xv9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        xv9 xv9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (xv9Var = this.g) != null) {
            xv9Var.setHotspot(centerX, centerY);
        }
        xv9 xv9Var2 = this.g;
        if (xv9Var2 != null) {
            xv9Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
