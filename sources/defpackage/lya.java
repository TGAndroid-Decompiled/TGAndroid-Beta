package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class lya extends o35 implements sa4 {
    public static final int w = 0;
    public final ta4 f;
    public final pw9 h;
    public final n35[] n;
    public final hvb r;
    public int s;

    public lya(Context context, hvb hvbVar, pw9 pw9Var) {
        super(context);
        this.f = new ta4(0, this, j63.h, 1600L);
        this.h = pw9Var;
        this.r = hvbVar;
        int i = lvb.Nl;
        int p1 = lvb.p1(0.09411765f, lvb.v0(i, hvbVar));
        lvb.p1(0.1254902f, lvb.v0(i, hvbVar));
        this.e.setColor(p1);
        this.n = new n35[]{n35.c(context, hvbVar, m35.I, 2131749406), n35.c(context, hvbVar, m35.x, 2131749423), n35.c(context, hvbVar, m35.L, 2131749404)};
        int i2 = 0;
        while (true) {
            n35[] n35VarArr = this.n;
            if (i2 < n35VarArr.length) {
                this.a.addView(n35VarArr[i2], j0f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            } else {
                n35VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            n35[] n35VarArr = this.n;
            n35VarArr[i2].f(false, true);
            n35VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - pl.M(8.0f);
        Rect rect = this.c;
        rect.set(pl.W1(f / 3.0f, pl.M(8.0f), getMeasuredWidth() - pl.M(8.0f)), pl.M(8.0f), pl.W1((f + 1.0f) / 3.0f, pl.M(8.0f), getMeasuredWidth() - pl.M(8.0f)), measuredHeight);
        int M = pl.M(this.b * 7.0f);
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
    public final void J(float f, int i) {
    }
}
