package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class fd5 {
    public final ore d;
    public final ore e;
    public final ore f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final gd5[] c = new gd5[4];
    public boolean h = true;
    public final un i = new un(new u65(this, (byte) 9), 320, t43.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public fd5() {
        int i = 0;
        while (true) {
            gd5[] gd5VarArr = this.c;
            if (i < gd5VarArr.length) {
                gd5VarArr[i] = new gd5(i);
                i++;
            } else {
                this.a.setColor(ave.v0(null, ave.ch, false));
                this.d = new ore(rf6.M0(2131751744, null), 12.0f, pm.o());
                ore oreVar = new ore(rf6.M0(2131751742, null), 11.0f, null);
                oreVar.l(99);
                oreVar.o(pm.M(200.0f));
                oreVar.k(pm.M(2.66f));
                this.e = oreVar;
                this.f = new ore(rf6.M0(2131751743, null), 14.0f, pm.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        ore oreVar = this.d;
        oreVar.p = f - pm.M(132.0f);
        int f3 = en2.f(f2, this.j, ave.v0(null, ave.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = oreVar.j() + pm.M(86.0f) + pm.M(14.0f);
        float M2 = pm.M(28.0f);
        float M3 = pm.M(232.0f);
        float h = this.e.h() + pm.M(54.0f) + pm.M(50.0f);
        float V1 = pm.V1(j, M3, f2);
        float V12 = pm.V1(M2, h, f2);
        float Y1 = pm.Y1(f2, pm.M(14.0f), pm.M(16.0f));
        RectF rectF = pm.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = pm.M(18.0f);
        int M5 = pm.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = pm.M(7.0f);
        int M7 = pm.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = pm.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, pm.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - pm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        gd5[] gd5VarArr = this.c;
        boolean b = gd5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((pm.M(10.0f) + (pm.M(27.0f) + ((int) rectF.left))) - f4, f5, pm.M(10.0f) + pm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (gd5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        oreVar.c(f7 - (oreVar.j() / 2.0f), M2 / 2.0f, pm.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((pm.M(10.0f) + (((int) rectF.right) - pm.M(47.0f))) - f4, f5, pm.M(10.0f) + (((int) rectF.right) - pm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        if (gd5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((pm.M(10.0f) + (((int) rectF.right) - pm.M(27.0f))) - f4, f5, pm.M(10.0f) + (((int) rectF.right) - pm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        if (!gd5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(pm.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), pm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - pm.M(40.0f), rectF.right, pm.M(0.66f) + (h - pm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - pm.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        boolean z;
        String str;
        boolean z2;
        if (strArr == null) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        for (int i = 0; i < 4; i++) {
            gd5 gd5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            qb2 qb2Var = gd5Var.k;
            boolean z3 = gd5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            gd5Var.f = z2;
            if (str != null && (gd5Var.d == null || !TextUtils.equals(gd5Var.l, str))) {
                en enVar = gd5Var.d;
                if (enVar != null) {
                    enVar.n(qb2Var);
                }
                gd5Var.c = wx3.g(str);
                int k = zhf.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.w();
                en.v();
                gd5Var.d = drawable;
                gd5Var.l = str;
                drawable.q(str);
                gd5Var.c();
                if (gd5Var.j) {
                    gd5Var.d.a(qb2Var);
                }
            }
            if (gd5Var.f && !z3) {
                gd5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
