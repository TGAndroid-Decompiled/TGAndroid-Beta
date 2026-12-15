package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class if5 {
    public final tub d;
    public final tub e;
    public final tub f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final jf5[] c = new jf5[4];
    public boolean h = true;
    public final gn i = new gn(new wb5(this, (byte) 3), 320, f73.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public if5() {
        int i = 0;
        while (true) {
            jf5[] jf5VarArr = this.c;
            if (i < jf5VarArr.length) {
                jf5VarArr[i] = new jf5(i);
                i++;
            } else {
                this.a.setColor(cyb.v0(null, cyb.ch, false));
                this.d = new tub(hi6.M0(2131751780, null), 12.0f, bm.o());
                tub tubVar = new tub(hi6.M0(2131751778, null), 11.0f, null);
                tubVar.l(99);
                tubVar.o(bm.M(200.0f));
                tubVar.k(bm.M(2.66f));
                this.e = tubVar;
                this.f = new tub(hi6.M0(2131751779, null), 14.0f, bm.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        tub tubVar = this.d;
        tubVar.p = f - bm.M(132.0f);
        int f3 = hp2.f(f2, this.j, cyb.v0(null, cyb.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = tubVar.j() + bm.M(86.0f) + bm.M(14.0f);
        float M2 = bm.M(28.0f);
        float M3 = bm.M(232.0f);
        float h = this.e.h() + bm.M(54.0f) + bm.M(50.0f);
        float U1 = bm.U1(j, M3, f2);
        float U12 = bm.U1(M2, h, f2);
        float X1 = bm.X1(f2, bm.M(14.0f), bm.M(16.0f));
        RectF rectF = bm.P;
        rectF.set((f - U1) / 2.0f, 0.0f, (f + U1) / 2.0f, U12);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = bm.M(18.0f);
        int M5 = bm.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = bm.M(7.0f);
        int M7 = bm.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = bm.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, bm.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - bm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        jf5[] jf5VarArr = this.c;
        boolean b = jf5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((bm.M(10.0f) + (bm.M(27.0f) + ((int) rectF.left))) - f4, f5, bm.M(10.0f) + bm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (jf5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        tubVar.c(f7 - (tubVar.j() / 2.0f), M2 / 2.0f, bm.U1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (jf5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (!jf5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(bm.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), bm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - bm.M(40.0f), rectF.right, bm.M(0.66f) + (h - bm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - bm.M(20.0f), f2, -1, canvas);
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
            jf5 jf5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            jd2 jd2Var = jf5Var.k;
            boolean z3 = jf5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            jf5Var.f = z2;
            if (str != null && (jf5Var.d == null || !TextUtils.equals(jf5Var.l, str))) {
                qm qmVar = jf5Var.d;
                if (qmVar != null) {
                    qmVar.n(jd2Var);
                }
                jf5Var.c = qy3.g(str);
                int k = dlc.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                qm.w();
                jf5Var.d = drawable;
                jf5Var.l = str;
                drawable.q(str);
                jf5Var.c();
                if (jf5Var.j) {
                    jf5Var.d.a(jd2Var);
                }
            }
            if (jf5Var.f && !z3) {
                jf5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
