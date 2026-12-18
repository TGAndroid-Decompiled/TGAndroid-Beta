package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class mw4 {
    public final bf2 a;
    public final v61 d;
    public int f;
    public w2a g;
    public um6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public mw4(bf2 bf2Var) {
        this.a = bf2Var;
        this.d = new v61(bf2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        w2a w2aVar = this.g;
        Rect rect = this.c;
        if (w2aVar != null) {
            w2aVar.setBounds(rect);
            this.g.draw(canvas);
        }
        um6 um6Var = this.h;
        if (z) {
            if (um6Var == null) {
                um6 um6Var2 = new um6();
                this.h = um6Var2;
                um6Var2.D = true;
            } else if (um6Var.c() || this.h.d()) {
                um6 um6Var3 = this.h;
                um6Var3.b = -1L;
                um6Var3.c = -1L;
            }
        } else if (um6Var != null && !um6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        um6 um6Var4 = this.h;
        if (um6Var4 != null && !um6Var4.c()) {
            this.h.m(this.b);
            this.h.h(j6c.p1(0.7f, this.f), j6c.p1(1.3f, this.f), j6c.p1(1.5f, this.f), j6c.p1(2.0f, this.f));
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
        int M2 = cm.M(4.0f) + (((int) j6c.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, hwa.U0) - 1);
        float min = Math.min(9, hwa.U0);
        float min2 = Math.min(3, hwa.U0);
        float f2 = -cm.M(y40.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -cm.M(3.0f);
        float M3 = cm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + cm.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + cm.M(B);
        this.b.rewind();
        if (!z) {
            max = hwa.U0 / 2.0f;
        }
        float M4 = cm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < cm.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > cm.M(f5)) {
            float M5 = cm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float z2 = nk4.z(M3, f3, 0.45f, f3);
                M = cm.M(min) << 1;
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
                float z3 = nk4.z(M3, f3, 0.55f, f3);
                float f7 = z3 - f3;
                rectF.set(f - f7, f3, f, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = cm.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = cm.M(min) << 1;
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
            w2a w2aVar = this.g;
            if (w2aVar == null) {
                this.g = j6c.c0(i, 2, -1);
            } else {
                j6c.F1(w2aVar, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        w2a w2aVar;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (w2aVar = this.g) != null) {
            w2aVar.setHotspot(centerX, centerY);
        }
        w2a w2aVar2 = this.g;
        if (w2aVar2 != null) {
            w2aVar2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
