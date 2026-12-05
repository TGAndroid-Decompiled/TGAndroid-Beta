package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class bd5 {
    public final asb d;
    public final asb e;
    public final asb f;
    public tb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final cd5[] c = new cd5[4];
    public boolean h = true;
    public final um i = new um(new xc5(this, (byte) 1), 320, j63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public bd5() {
        int i = 0;
        while (true) {
            cd5[] cd5VarArr = this.c;
            if (i < cd5VarArr.length) {
                cd5VarArr[i] = new cd5(i);
                i++;
            } else {
                this.a.setColor(lvb.w0(null, lvb.kh, false));
                this.d = new asb(ag6.M0(2131751778, null), 12.0f, pl.o());
                asb asbVar = new asb(ag6.M0(2131751776, null), 11.0f, null);
                asbVar.l(99);
                asbVar.o(pl.M(200.0f));
                asbVar.k(pl.M(2.66f));
                this.e = asbVar;
                this.f = new asb(ag6.M0(2131751777, null), 14.0f, pl.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        asb asbVar = this.d;
        asbVar.p = f - pl.M(132.0f);
        int f3 = mo2.f(f2, this.j, lvb.w0(null, lvb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = asbVar.j() + pl.M(86.0f) + pl.M(14.0f);
        float M2 = pl.M(28.0f);
        float M3 = pl.M(232.0f);
        float h = this.e.h() + pl.M(54.0f) + pl.M(50.0f);
        float T1 = pl.T1(j, M3, f2);
        float T12 = pl.T1(M2, h, f2);
        float W1 = pl.W1(f2, pl.M(14.0f), pl.M(16.0f));
        RectF rectF = pl.P;
        rectF.set((f - T1) / 2.0f, 0.0f, (f + T1) / 2.0f, T12);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = pl.M(18.0f);
        int M5 = pl.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = pl.M(7.0f);
        int M7 = pl.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = pl.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, pl.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - pl.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        cd5[] cd5VarArr = this.c;
        boolean b = cd5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((pl.M(10.0f) + (pl.M(27.0f) + ((int) rectF.left))) - f4, f5, pl.M(10.0f) + pl.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (cd5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        asbVar.c(f7 - (asbVar.j() / 2.0f), M2 / 2.0f, pl.T1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((pl.M(10.0f) + (((int) rectF.right) - pl.M(47.0f))) - f4, f5, pl.M(10.0f) + (((int) rectF.right) - pl.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        if (cd5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((pl.M(10.0f) + (((int) rectF.right) - pl.M(27.0f))) - f4, f5, pl.M(10.0f) + (((int) rectF.right) - pl.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        if (!cd5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(pl.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), pl.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - pl.M(40.0f), rectF.right, pl.M(0.66f) + (h - pl.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - pl.M(20.0f), f2, -1, canvas);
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
            cd5 cd5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            wc2 wc2Var = cd5Var.k;
            boolean z3 = cd5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            cd5Var.f = z2;
            if (str != null && (cd5Var.d == null || !TextUtils.equals(cd5Var.l, str))) {
                em emVar = cd5Var.d;
                if (emVar != null) {
                    emVar.n(wc2Var);
                }
                cd5Var.c = ux3.g(str);
                int k = nic.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                em.w();
                cd5Var.d = drawable;
                cd5Var.l = str;
                drawable.q(str);
                cd5Var.c();
                if (cd5Var.j) {
                    cd5Var.d.a(wc2Var);
                }
            }
            if (cd5Var.f && !z3) {
                cd5Var.e = false;
            }
        }
        tb tbVar = this.g;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }
}
