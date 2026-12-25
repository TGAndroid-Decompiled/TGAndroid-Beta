package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class p9b extends nb5 implements fg4 {
    public static final int w = 0;
    public final gg4 f;
    public final yw9 h;
    public final mb5[] n;
    public final z6c r;
    public int s;

    public p9b(Context context, z6c z6cVar, yw9 yw9Var) {
        super(context);
        this.f = new gg4(0, this, k93.h, 1600L);
        this.h = yw9Var;
        this.r = z6cVar;
        int i = d7c.Fl;
        int q1 = d7c.q1(0.09411765f, d7c.u0(i, z6cVar));
        d7c.q1(0.1254902f, d7c.u0(i, z6cVar));
        this.e.setColor(q1);
        this.n = new mb5[]{mb5.c(context, z6cVar, lb5.L, 2131749314), mb5.c(context, z6cVar, lb5.x, 2131749331), mb5.c(context, z6cVar, lb5.O, 2131749312)};
        int i2 = 0;
        while (true) {
            mb5[] mb5VarArr = this.n;
            if (i2 < mb5VarArr.length) {
                this.a.addView(mb5VarArr[i2], eff.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            } else {
                mb5VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            mb5[] mb5VarArr = this.n;
            mb5VarArr[i2].f(false, true);
            mb5VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - cn.M(8.0f);
        Rect rect = this.c;
        rect.set(cn.Y1(f / 3.0f, cn.M(8.0f), getMeasuredWidth() - cn.M(8.0f)), cn.M(8.0f), cn.Y1((f + 1.0f) / 3.0f, cn.M(8.0f), getMeasuredWidth() - cn.M(8.0f)), measuredHeight);
        int M = cn.M(this.b * 7.0f);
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
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        b();
        invalidate();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
