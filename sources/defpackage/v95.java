package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class v95 {
    public final enb d;
    public final enb e;
    public final enb f;
    public sb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final w95[] c = new w95[4];
    public boolean h = true;
    public final lm i = new lm(new lm4(this, (byte) 26), 320, t43.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public v95() {
        int i = 0;
        while (true) {
            w95[] w95VarArr = this.c;
            if (i < w95VarArr.length) {
                w95VarArr[i] = new w95(i);
                i++;
            } else {
                this.a.setColor(pqb.w0(null, pqb.kh, false));
                this.d = new enb(sc6.M0(2131751778, null), 12.0f, gl.o());
                enb enbVar = new enb(sc6.M0(2131751776, null), 11.0f, null);
                enbVar.l(99);
                enbVar.o(gl.M(200.0f));
                enbVar.k(gl.M(2.66f));
                this.e = enbVar;
                this.f = new enb(sc6.M0(2131751777, null), 14.0f, gl.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        enb enbVar = this.d;
        enbVar.p = f - gl.M(132.0f);
        int f3 = en2.f(f2, this.j, pqb.w0(null, pqb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = enbVar.j() + gl.M(86.0f) + gl.M(14.0f);
        float M2 = gl.M(28.0f);
        float M3 = gl.M(232.0f);
        float h = this.e.h() + gl.M(54.0f) + gl.M(50.0f);
        float S1 = gl.S1(j, M3, f2);
        float S12 = gl.S1(M2, h, f2);
        float V1 = gl.V1(f2, gl.M(14.0f), gl.M(16.0f));
        RectF rectF = gl.P;
        rectF.set((f - S1) / 2.0f, 0.0f, (f + S1) / 2.0f, S12);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = gl.M(18.0f);
        int M5 = gl.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = gl.M(7.0f);
        int M7 = gl.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = gl.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, gl.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - gl.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        w95[] w95VarArr = this.c;
        boolean b = w95VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((gl.M(10.0f) + (gl.M(27.0f) + ((int) rectF.left))) - f4, f5, gl.M(10.0f) + gl.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (w95VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        enbVar.c(f7 - (enbVar.j() / 2.0f), M2 / 2.0f, gl.S1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((gl.M(10.0f) + (((int) rectF.right) - gl.M(47.0f))) - f4, f5, gl.M(10.0f) + (((int) rectF.right) - gl.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        if (w95VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((gl.M(10.0f) + (((int) rectF.right) - gl.M(27.0f))) - f4, f5, gl.M(10.0f) + (((int) rectF.right) - gl.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        if (!w95VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(gl.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), gl.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - gl.M(40.0f), rectF.right, gl.M(0.66f) + (h - gl.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - gl.M(20.0f), f2, -1, canvas);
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
            w95 w95Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            qb2 qb2Var = w95Var.k;
            boolean z3 = w95Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            w95Var.f = z2;
            if (str != null && (w95Var.d == null || !TextUtils.equals(w95Var.l, str))) {
                vl vlVar = w95Var.d;
                if (vlVar != null) {
                    vlVar.n(qb2Var);
                }
                w95Var.c = yv3.g(str);
                int k = pdc.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                vl.w();
                w95Var.d = drawable;
                w95Var.l = str;
                drawable.q(str);
                w95Var.c();
                if (w95Var.j) {
                    w95Var.d.a(qb2Var);
                }
            }
            if (w95Var.f && !z3) {
                w95Var.e = false;
            }
        }
        sb sbVar = this.g;
        if (sbVar != null) {
            sbVar.invalidate();
        }
    }
}
