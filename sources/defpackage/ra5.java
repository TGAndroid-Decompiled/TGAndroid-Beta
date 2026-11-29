package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ra5 {
    public final qnb d;
    public final qnb e;
    public final qnb f;
    public tb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final sa5[] c = new sa5[4];
    public boolean h = true;
    public final mn i = new mn(new na5(this, (byte) 1), 320, r53.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public ra5() {
        int i = 0;
        while (true) {
            sa5[] sa5VarArr = this.c;
            if (i < sa5VarArr.length) {
                sa5VarArr[i] = new sa5(i);
                i++;
            } else {
                this.a.setColor(brb.w0(null, brb.kh, false));
                this.d = new qnb(nd6.M0(2131751754, null), 12.0f, hm.o());
                qnb qnbVar = new qnb(nd6.M0(2131751752, null), 11.0f, null);
                qnbVar.l(99);
                qnbVar.o(hm.L(200.0f));
                qnbVar.k(hm.L(2.66f));
                this.e = qnbVar;
                this.f = new qnb(nd6.M0(2131751753, null), 14.0f, hm.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int L;
        canvas.save();
        qnb qnbVar = this.d;
        qnbVar.p = f - hm.L(132.0f);
        int f3 = co2.f(f2, this.j, brb.w0(null, brb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = qnbVar.j() + hm.L(86.0f) + hm.L(14.0f);
        float L2 = hm.L(28.0f);
        float L3 = hm.L(232.0f);
        float h = this.e.h() + hm.L(54.0f) + hm.L(50.0f);
        float R1 = hm.R1(j, L3, f2);
        float R12 = hm.R1(L2, h, f2);
        float U1 = hm.U1(f2, hm.L(14.0f), hm.L(16.0f));
        RectF rectF = hm.P;
        rectF.set((f - R1) / 2.0f, 0.0f, (f + R1) / 2.0f, R12);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int L4 = hm.L(18.0f);
        int L5 = hm.L(30.0f);
        int i = L4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int L6 = hm.L(7.0f);
        int L7 = hm.L(10.0f);
        float f4 = L4 / 2.0f;
        float f5 = centerY;
        int L8 = hm.L(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((L7 + (L6 + ((int) rectF.left))) - f4, f5, hm.L(10.0f) + L8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (L << 1);
        float L9 = (int) ((L3 - hm.L(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * L9) + f8);
        float f10 = L5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + hm.L(27.33f)) - f10), f9 + f10, (int) (rectF.top + hm.L(27.33f) + f10));
        hm.a2(rectF2, rectF3, f2, rectF3);
        sa5[] sa5VarArr = this.c;
        boolean b = sa5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((hm.L(10.0f) + (hm.L(27.0f) + ((int) rectF.left))) - f4, f5, hm.L(10.0f) + hm.L(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * L9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + hm.L(27.33f)) - f10), f11 + f10, (int) (rectF.top + hm.L(27.33f) + f10));
        hm.a2(rectF2, rectF3, f2, rectF3);
        boolean z2 = true;
        if (sa5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        qnbVar.c(f7 - (qnbVar.j() / 2.0f), L2 / 2.0f, hm.R1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((hm.L(10.0f) + (((int) rectF.right) - hm.L(47.0f))) - f4, f5, hm.L(10.0f) + (((int) rectF.right) - hm.L(47.0f)) + f4, f6);
        float f12 = (int) ((L9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + hm.L(27.33f)) - f10), f12 + f10, (int) (rectF.top + hm.L(27.33f) + f10));
        hm.a2(rectF2, rectF3, f2, rectF3);
        if (sa5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((hm.L(10.0f) + (((int) rectF.right) - hm.L(27.0f))) - f4, f5, hm.L(10.0f) + (((int) rectF.right) - hm.L(27.0f)) + f4, f6);
        float f13 = (int) ((L9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + hm.L(27.33f)) - f10), f13 + f10, (int) (rectF.top + hm.L(27.33f) + f10));
        hm.a2(rectF2, rectF3, f2, rectF3);
        if (!sa5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(hm.L(16.0f) + (rectF.centerX() - (L3 / 2.0f)), hm.L(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - hm.L(40.0f), rectF.right, hm.L(0.66f) + (h - hm.L(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - hm.L(20.0f), f2, -1, canvas);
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
            sa5 sa5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            nc2 nc2Var = sa5Var.k;
            boolean z3 = sa5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sa5Var.f = z2;
            if (str != null && (sa5Var.d == null || !TextUtils.equals(sa5Var.l, str))) {
                wm wmVar = sa5Var.d;
                if (wmVar != null) {
                    wmVar.n(nc2Var);
                }
                sa5Var.c = uw3.g(str);
                int k = aec.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                wm.w();
                sa5Var.d = drawable;
                sa5Var.l = str;
                drawable.q(str);
                sa5Var.c();
                if (sa5Var.j) {
                    sa5Var.d.a(nc2Var);
                }
            }
            if (sa5Var.f && !z3) {
                sa5Var.e = false;
            }
        }
        tb tbVar = this.g;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }
}
