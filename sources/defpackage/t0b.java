package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class t0b extends o55 implements nb4 {
    public static final int w = 0;
    public final ob4 f;
    public final kq9 h;
    public final n55[] n;
    public final rxb r;
    public int s;

    public t0b(Context context, rxb rxbVar, kq9 kq9Var) {
        super(context);
        this.f = new ob4(0, this, f73.h, 1600L);
        this.h = kq9Var;
        this.r = rxbVar;
        int i = vxb.Fl;
        int p1 = vxb.p1(0.09411765f, vxb.u0(i, rxbVar));
        vxb.p1(0.1254902f, vxb.u0(i, rxbVar));
        this.e.setColor(p1);
        this.n = new n55[]{n55.c(context, rxbVar, m55.I, 2131749381), n55.c(context, rxbVar, m55.x, 2131749398), n55.c(context, rxbVar, m55.L, 2131749379)};
        int i2 = 0;
        while (true) {
            n55[] n55VarArr = this.n;
            if (i2 < n55VarArr.length) {
                this.a.addView(n55VarArr[i2], x2f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            } else {
                n55VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            n55[] n55VarArr = this.n;
            n55VarArr[i2].f(false, true);
            n55VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - bm.M(8.0f);
        Rect rect = this.c;
        rect.set(bm.X1(f / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f)), bm.M(8.0f), bm.X1((f + 1.0f) / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f)), measuredHeight);
        int M = bm.M(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -M;
        rect2.inset(i, i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        b();
        invalidate();
    }

    @Override
    public final void F(float f, int i) {
    }
}
