package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class ps4 {
    public final yd2 a;
    public final e61 d;
    public int f;
    public wv9 g;
    public nh6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public ps4(yd2 yd2Var) {
        this.a = yd2Var;
        this.d = new e61(yd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        wv9 wv9Var = this.g;
        Rect rect = this.c;
        if (wv9Var != null) {
            wv9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        nh6 nh6Var = this.h;
        if (z) {
            if (nh6Var == null) {
                nh6 nh6Var2 = new nh6();
                this.h = nh6Var2;
                nh6Var2.D = true;
            } else if (nh6Var.c() || this.h.d()) {
                nh6 nh6Var3 = this.h;
                nh6Var3.b = -1L;
                nh6Var3.c = -1L;
            }
        } else if (nh6Var != null && !nh6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        nh6 nh6Var4 = this.h;
        if (nh6Var4 != null && !nh6Var4.c()) {
            this.h.m(this.b);
            this.h.h(cyb.p1(0.7f, this.f), cyb.p1(1.3f, this.f), cyb.p1(1.5f, this.f), cyb.p1(2.0f, this.f));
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
        int M2 = bm.M(4.0f) + (((int) cyb.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, goa.U0) - 1);
        float min = Math.min(9, goa.U0);
        float min2 = Math.min(3, goa.U0);
        float f2 = -bm.M(o40.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -bm.M(3.0f);
        float M3 = bm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + bm.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + bm.M(B);
        this.b.rewind();
        if (!z) {
            max = goa.U0 / 2.0f;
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
                float z2 = io4.z(M3, f3, 0.45f, f3);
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
                float z3 = io4.z(M3, f3, 0.55f, f3);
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
            wv9 wv9Var = this.g;
            if (wv9Var == null) {
                this.g = cyb.c0(i, 2, -1);
            } else {
                cyb.F1(wv9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        wv9 wv9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (wv9Var = this.g) != null) {
            wv9Var.setHotspot(centerX, centerY);
        }
        wv9 wv9Var2 = this.g;
        if (wv9Var2 != null) {
            wv9Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
