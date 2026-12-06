package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class hd5 {
    public final hsb d;
    public final hsb e;
    public final hsb f;
    public vb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final id5[] c = new id5[4];
    public boolean h = true;
    public final zm i = new zm(new dd5(this, (byte) 1), 320, n63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public hd5() {
        int i = 0;
        while (true) {
            id5[] id5VarArr = this.c;
            if (i < id5VarArr.length) {
                id5VarArr[i] = new id5(i);
                i++;
            } else {
                this.a.setColor(svb.x0(null, svb.ih, false));
                this.d = new hsb(fg6.M0(2131751779, null), 12.0f, ul.o());
                hsb hsbVar = new hsb(fg6.M0(2131751777, null), 11.0f, null);
                hsbVar.l(99);
                hsbVar.o(ul.M(200.0f));
                hsbVar.k(ul.M(2.66f));
                this.e = hsbVar;
                this.f = new hsb(fg6.M0(2131751778, null), 14.0f, ul.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        hsb hsbVar = this.d;
        hsbVar.p = f - ul.M(132.0f);
        int f3 = qo2.f(f2, this.j, svb.x0(null, svb.ih, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = hsbVar.j() + ul.M(86.0f) + ul.M(14.0f);
        float M2 = ul.M(28.0f);
        float M3 = ul.M(232.0f);
        float h = this.e.h() + ul.M(54.0f) + ul.M(50.0f);
        float T1 = ul.T1(j, M3, f2);
        float T12 = ul.T1(M2, h, f2);
        float W1 = ul.W1(f2, ul.M(14.0f), ul.M(16.0f));
        RectF rectF = ul.P;
        rectF.set((f - T1) / 2.0f, 0.0f, (f + T1) / 2.0f, T12);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = ul.M(18.0f);
        int M5 = ul.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = ul.M(7.0f);
        int M7 = ul.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = ul.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, ul.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - ul.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        id5[] id5VarArr = this.c;
        boolean b = id5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((ul.M(10.0f) + (ul.M(27.0f) + ((int) rectF.left))) - f4, f5, ul.M(10.0f) + ul.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (id5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        hsbVar.c(f7 - (hsbVar.j() / 2.0f), M2 / 2.0f, ul.T1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((ul.M(10.0f) + (((int) rectF.right) - ul.M(47.0f))) - f4, f5, ul.M(10.0f) + (((int) rectF.right) - ul.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        if (id5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((ul.M(10.0f) + (((int) rectF.right) - ul.M(27.0f))) - f4, f5, ul.M(10.0f) + (((int) rectF.right) - ul.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        if (!id5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(ul.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), ul.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - ul.M(40.0f), rectF.right, ul.M(0.66f) + (h - ul.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - ul.M(20.0f), f2, -1, canvas);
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
            id5 id5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            bd2 bd2Var = id5Var.k;
            boolean z3 = id5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            id5Var.f = z2;
            if (str != null && (id5Var.d == null || !TextUtils.equals(id5Var.l, str))) {
                jm jmVar = id5Var.d;
                if (jmVar != null) {
                    jmVar.n(bd2Var);
                }
                id5Var.c = yx3.g(str);
                int k = uic.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                jm.w();
                id5Var.d = drawable;
                id5Var.l = str;
                drawable.q(str);
                id5Var.c();
                if (id5Var.j) {
                    id5Var.d.a(bd2Var);
                }
            }
            if (id5Var.f && !z3) {
                id5Var.e = false;
            }
        }
        vb vbVar = this.g;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }
}
