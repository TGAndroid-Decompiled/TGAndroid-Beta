package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ag5 {
    public final qfe d;
    public final qfe e;
    public final qfe f;
    public ub g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final bg5[] c = new bg5[4];
    public boolean h = true;
    public final sn i = new sn(new r45(this, (byte) 12), 320, h63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public ag5() {
        int i = 0;
        while (true) {
            bg5[] bg5VarArr = this.c;
            if (i < bg5VarArr.length) {
                bg5VarArr[i] = new bg5(i);
                i++;
            } else {
                this.a.setColor(aje.v0(null, aje.ch, false));
                this.d = new qfe(ki6.M0(2131751744, null), 12.0f, nm.o());
                qfe qfeVar = new qfe(ki6.M0(2131751742, null), 11.0f, null);
                qfeVar.l(99);
                qfeVar.o(nm.M(200.0f));
                qfeVar.k(nm.M(2.66f));
                this.e = qfeVar;
                this.f = new qfe(ki6.M0(2131751743, null), 14.0f, nm.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        qfe qfeVar = this.d;
        qfeVar.p = f - nm.M(132.0f);
        int f3 = ro2.f(f2, this.j, aje.v0(null, aje.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = qfeVar.j() + nm.M(86.0f) + nm.M(14.0f);
        float M2 = nm.M(28.0f);
        float M3 = nm.M(232.0f);
        float h = this.e.h() + nm.M(54.0f) + nm.M(50.0f);
        float V1 = nm.V1(j, M3, f2);
        float V12 = nm.V1(M2, h, f2);
        float Y1 = nm.Y1(f2, nm.M(14.0f), nm.M(16.0f));
        RectF rectF = nm.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = nm.M(18.0f);
        int M5 = nm.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = nm.M(7.0f);
        int M7 = nm.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = nm.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, nm.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - nm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        bg5[] bg5VarArr = this.c;
        boolean b = bg5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((nm.M(10.0f) + (nm.M(27.0f) + ((int) rectF.left))) - f4, f5, nm.M(10.0f) + nm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (bg5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        qfeVar.c(f7 - (qfeVar.j() / 2.0f), M2 / 2.0f, nm.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((nm.M(10.0f) + (((int) rectF.right) - nm.M(47.0f))) - f4, f5, nm.M(10.0f) + (((int) rectF.right) - nm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        if (bg5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((nm.M(10.0f) + (((int) rectF.right) - nm.M(27.0f))) - f4, f5, nm.M(10.0f) + (((int) rectF.right) - nm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        if (!bg5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(nm.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), nm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - nm.M(40.0f), rectF.right, nm.M(0.66f) + (h - nm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - nm.M(20.0f), f2, -1, canvas);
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
            bg5 bg5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            xc2 xc2Var = bg5Var.k;
            boolean z3 = bg5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            bg5Var.f = z2;
            if (str != null && (bg5Var.d == null || !TextUtils.equals(bg5Var.l, str))) {
                cn cnVar = bg5Var.d;
                if (cnVar != null) {
                    cnVar.n(xc2Var);
                }
                bg5Var.c = nz3.g(str);
                int k = b6f.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.w();
                cn.v();
                bg5Var.d = drawable;
                bg5Var.l = str;
                drawable.q(str);
                bg5Var.c();
                if (bg5Var.j) {
                    bg5Var.d.a(xc2Var);
                }
            }
            if (bg5Var.f && !z3) {
                bg5Var.e = false;
            }
        }
        ub ubVar = this.g;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }
}
