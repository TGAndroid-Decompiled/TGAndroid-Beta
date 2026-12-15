package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class jf5 {
    public final vub d;
    public final vub e;
    public final vub f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final kf5[] c = new kf5[4];
    public boolean h = true;
    public final gn i = new gn(new xb5(this, (byte) 3), 320, f73.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public jf5() {
        int i = 0;
        while (true) {
            kf5[] kf5VarArr = this.c;
            if (i < kf5VarArr.length) {
                kf5VarArr[i] = new kf5(i);
                i++;
            } else {
                this.a.setColor(eyb.v0(null, eyb.ch, false));
                this.d = new vub(ii6.M0(2131751780, null), 12.0f, bm.o());
                vub vubVar = new vub(ii6.M0(2131751778, null), 11.0f, null);
                vubVar.l(99);
                vubVar.o(bm.M(200.0f));
                vubVar.k(bm.M(2.66f));
                this.e = vubVar;
                this.f = new vub(ii6.M0(2131751779, null), 14.0f, bm.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        vub vubVar = this.d;
        vubVar.p = f - bm.M(132.0f);
        int f3 = hp2.f(f2, this.j, eyb.v0(null, eyb.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = vubVar.j() + bm.M(86.0f) + bm.M(14.0f);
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
        kf5[] kf5VarArr = this.c;
        boolean b = kf5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((bm.M(10.0f) + (bm.M(27.0f) + ((int) rectF.left))) - f4, f5, bm.M(10.0f) + bm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (kf5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        vubVar.c(f7 - (vubVar.j() / 2.0f), M2 / 2.0f, bm.U1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (kf5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (!kf5VarArr[3].b(canvas, rectF3, f2)) {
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
            kf5 kf5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            jd2 jd2Var = kf5Var.k;
            boolean z3 = kf5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            kf5Var.f = z2;
            if (str != null && (kf5Var.d == null || !TextUtils.equals(kf5Var.l, str))) {
                qm qmVar = kf5Var.d;
                if (qmVar != null) {
                    qmVar.n(jd2Var);
                }
                kf5Var.c = ry3.g(str);
                int k = glc.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                qm.w();
                kf5Var.d = drawable;
                kf5Var.l = str;
                drawable.q(str);
                kf5Var.c();
                if (kf5Var.j) {
                    kf5Var.d.a(jd2Var);
                }
            }
            if (kf5Var.f && !z3) {
                kf5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
