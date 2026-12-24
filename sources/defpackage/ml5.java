package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ml5 {
    public final z4c d;
    public final z4c e;
    public final z4c f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final nl5[] c = new nl5[4];
    public boolean h = true;
    public final io i = new io(new rb5(this, (byte) 10), 320, m93.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public ml5() {
        int i = 0;
        while (true) {
            nl5[] nl5VarArr = this.c;
            if (i < nl5VarArr.length) {
                nl5VarArr[i] = new nl5(i);
                i++;
            } else {
                this.a.setColor(l8c.v0(null, l8c.ch, false));
                this.d = new z4c(xo6.M0(2131751744, null), 12.0f, cn.o());
                z4c z4cVar = new z4c(xo6.M0(2131751742, null), 11.0f, null);
                z4cVar.l(99);
                z4cVar.o(cn.M(200.0f));
                z4cVar.k(cn.M(2.66f));
                this.e = z4cVar;
                this.f = new z4c(xo6.M0(2131751743, null), 14.0f, cn.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        z4c z4cVar = this.d;
        z4cVar.p = f - cn.M(132.0f);
        int f3 = or2.f(f2, this.j, l8c.v0(null, l8c.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = z4cVar.j() + cn.M(86.0f) + cn.M(14.0f);
        float M2 = cn.M(28.0f);
        float M3 = cn.M(232.0f);
        float h = this.e.h() + cn.M(54.0f) + cn.M(50.0f);
        float V1 = cn.V1(j, M3, f2);
        float V12 = cn.V1(M2, h, f2);
        float Y1 = cn.Y1(f2, cn.M(14.0f), cn.M(16.0f));
        RectF rectF = cn.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = cn.M(18.0f);
        int M5 = cn.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = cn.M(7.0f);
        int M7 = cn.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = cn.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, cn.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - cn.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + cn.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + cn.M(27.33f) + f10));
        cn.e2(f2, rectF2, rectF3, rectF3);
        nl5[] nl5VarArr = this.c;
        boolean b = nl5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((cn.M(10.0f) + (cn.M(27.0f) + ((int) rectF.left))) - f4, f5, cn.M(10.0f) + cn.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + cn.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + cn.M(27.33f) + f10));
        cn.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (nl5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        z4cVar.c(f7 - (z4cVar.j() / 2.0f), M2 / 2.0f, cn.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((cn.M(10.0f) + (((int) rectF.right) - cn.M(47.0f))) - f4, f5, cn.M(10.0f) + (((int) rectF.right) - cn.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + cn.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + cn.M(27.33f) + f10));
        cn.e2(f2, rectF2, rectF3, rectF3);
        if (nl5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((cn.M(10.0f) + (((int) rectF.right) - cn.M(27.0f))) - f4, f5, cn.M(10.0f) + (((int) rectF.right) - cn.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + cn.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + cn.M(27.33f) + f10));
        cn.e2(f2, rectF2, rectF3, rectF3);
        if (!nl5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(cn.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), cn.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - cn.M(40.0f), rectF.right, cn.M(0.66f) + (h - cn.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - cn.M(20.0f), f2, -1, canvas);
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
            nl5 nl5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            nf2 nf2Var = nl5Var.k;
            boolean z3 = nl5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            nl5Var.f = z2;
            if (str != null && (nl5Var.d == null || !TextUtils.equals(nl5Var.l, str))) {
                rn rnVar = nl5Var.d;
                if (rnVar != null) {
                    rnVar.n(nf2Var);
                }
                nl5Var.c = u24.g(str);
                int k = hwc.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.w();
                rn.v();
                nl5Var.d = drawable;
                nl5Var.l = str;
                drawable.q(str);
                nl5Var.c();
                if (nl5Var.j) {
                    nl5Var.d.a(nf2Var);
                }
            }
            if (nl5Var.f && !z3) {
                nl5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
