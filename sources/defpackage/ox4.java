package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class ox4 {
    public final dg2 a;
    public final t71 d;
    public int f;
    public k3a g;
    public ao6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public ox4(dg2 dg2Var) {
        this.a = dg2Var;
        this.d = new t71(dg2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        k3a k3aVar = this.g;
        Rect rect = this.c;
        if (k3aVar != null) {
            k3aVar.setBounds(rect);
            this.g.draw(canvas);
        }
        ao6 ao6Var = this.h;
        if (z) {
            if (ao6Var == null) {
                ao6 ao6Var2 = new ao6();
                this.h = ao6Var2;
                ao6Var2.D = true;
            } else if (ao6Var.c() || this.h.d()) {
                ao6 ao6Var3 = this.h;
                ao6Var3.b = -1L;
                ao6Var3.c = -1L;
            }
        } else if (ao6Var != null && !ao6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        ao6 ao6Var4 = this.h;
        if (ao6Var4 != null && !ao6Var4.c()) {
            this.h.m(this.b);
            this.h.h(d7c.q1(0.7f, this.f), d7c.q1(1.3f, this.f), d7c.q1(1.5f, this.f), d7c.q1(2.0f, this.f));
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
        int M2 = cn.M(4.0f) + (((int) d7c.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, xwa.U0) - 1);
        float min = Math.min(9, xwa.U0);
        float min2 = Math.min(3, xwa.U0);
        float f2 = -cn.M(y50.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -cn.M(3.0f);
        float M3 = cn.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + cn.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + cn.M(B);
        this.b.rewind();
        if (!z) {
            max = xwa.U0 / 2.0f;
        }
        float M4 = cn.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < cn.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > cn.M(f5)) {
            float M5 = cn.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float z2 = pl4.z(M3, f3, 0.45f, f3);
                M = cn.M(min) << 1;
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
                float z3 = pl4.z(M3, f3, 0.55f, f3);
                float f7 = z3 - f3;
                rectF.set(f - f7, f3, f, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = cn.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = cn.M(min) << 1;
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
            k3a k3aVar = this.g;
            if (k3aVar == null) {
                this.g = d7c.d0(i, 2, -1);
            } else {
                d7c.G1(k3aVar, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        k3a k3aVar;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (k3aVar = this.g) != null) {
            k3aVar.setHotspot(centerX, centerY);
        }
        k3a k3aVar2 = this.g;
        if (k3aVar2 != null) {
            k3aVar2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
