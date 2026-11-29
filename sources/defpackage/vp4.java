package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class vp4 {
    public final bd2 a;
    public final v51 d;
    public int f;
    public hg0 g;
    public uc6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public vp4(bd2 bd2Var) {
        this.a = bd2Var;
        this.d = new v51(bd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        hg0 hg0Var = this.g;
        Rect rect = this.c;
        if (hg0Var != null) {
            hg0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        uc6 uc6Var = this.h;
        if (z) {
            if (uc6Var == null) {
                uc6 uc6Var2 = new uc6();
                this.h = uc6Var2;
                uc6Var2.D = true;
            } else if (uc6Var.c() || this.h.d()) {
                uc6 uc6Var3 = this.h;
                uc6Var3.b = -1L;
                uc6Var3.c = -1L;
            }
        } else if (uc6Var != null && !uc6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        uc6 uc6Var4 = this.h;
        if (uc6Var4 != null && !uc6Var4.c()) {
            this.h.l(this.b);
            this.h.g(brb.p1(0.7f, this.f), brb.p1(1.3f, this.f), brb.p1(1.5f, this.f), brb.p1(2.0f, this.f));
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
        float L;
        int L2 = hm.L(4.0f) + (((int) brb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, rha.U0) - 1);
        float min = Math.min(9, rha.U0);
        float min2 = Math.min(3, rha.U0);
        float f2 = -hm.L(b10.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -hm.L(3.0f);
        float L3 = hm.L(5.0f) + L2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + hm.L(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + hm.L(B);
        this.b.rewind();
        if (!z) {
            max = rha.U0 / 2.0f;
        }
        float L4 = hm.L(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + L4, L4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < hm.L(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > hm.L(f5)) {
            float L5 = hm.L(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = te4.A(L3, f3, 0.45f, f3);
                L = hm.L(min) << 1;
                rectF.set(f - L, f3, f, f3 + L);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, A - L5, L5 + lineWidth, A);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f6 = lineWidth2 - (L3 - A);
                rectF.set(f6, A, lineWidth2, L3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f6, A, lineWidth2, L3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float A2 = te4.A(L3, f3, 0.55f, f3);
                float f7 = A2 - f3;
                rectF.set(f - f7, f3, f, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                L = hm.L(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + L5, L5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - L, L3 - L, lineWidth2, L3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            L = hm.L(min) << 1;
            float f8 = f - L;
            rectF.set(f8, f3, f, f3 + L);
            this.b.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(f8, L3 - L, f, L3);
            this.b.arcTo(rectF, 0.0f, 90.0f);
        }
        rectF.set(f2, L3 - L, L + f2, L3);
        this.b.arcTo(rectF, 90.0f, 90.0f);
        this.b.close();
        this.c.set((int) f2, (int) f3, (int) Math.max(lineWidth, lineWidth2), (int) L3);
    }

    public final void c(int i) {
        if (this.f != i) {
            hg0 hg0Var = this.g;
            if (hg0Var == null) {
                this.g = brb.f0(i, 2, -1);
            } else {
                brb.F1(hg0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        hg0 hg0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (hg0Var = this.g) != null) {
            hg0Var.setHotspot(centerX, centerY);
        }
        hg0 hg0Var2 = this.g;
        if (hg0Var2 != null) {
            hg0Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
