package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class fza extends h75 implements kc4 {
    public static final int w = 0;
    public final lc4 f;
    public final mo9 h;
    public final g75[] n;
    public final wie r;
    public int s;

    public fza(Context context, wie wieVar, mo9 mo9Var) {
        super(context);
        this.f = new lc4(0, this, h63.h, 1600L);
        this.h = mo9Var;
        this.r = wieVar;
        int i = aje.Fl;
        int q1 = aje.q1(0.09411765f, aje.u0(i, wieVar));
        aje.q1(0.1254902f, aje.u0(i, wieVar));
        this.e.setColor(q1);
        this.n = new g75[]{g75.c(context, wieVar, f75.L, 2131749314), g75.c(context, wieVar, f75.x, 2131749331), g75.c(context, wieVar, f75.O, 2131749312)};
        int i2 = 0;
        while (true) {
            g75[] g75VarArr = this.n;
            if (i2 < g75VarArr.length) {
                this.a.addView(g75VarArr[i2], nqh.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            } else {
                g75VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            g75[] g75VarArr = this.n;
            g75VarArr[i2].f(false, true);
            g75VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - nm.M(8.0f);
        Rect rect = this.c;
        rect.set(nm.Y1(f / 3.0f, nm.M(8.0f), getMeasuredWidth() - nm.M(8.0f)), nm.M(8.0f), nm.Y1((f + 1.0f) / 3.0f, nm.M(8.0f), getMeasuredWidth() - nm.M(8.0f)), measuredHeight);
        int M = nm.M(this.b * 7.0f);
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
    public final void a0(float f, int i) {
    }
}
