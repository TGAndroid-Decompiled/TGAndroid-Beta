package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class aua extends o15 implements v94 {
    public static final int w = 0;
    public final w94 f;
    public final kk9 h;
    public final n15[] n;
    public final wqb r;
    public int s;

    public aua(Context context, wqb wqbVar, kk9 kk9Var) {
        super(context);
        this.f = new w94(0, this, r53.h, 1600L);
        this.h = kk9Var;
        this.r = wqbVar;
        int i = brb.Nl;
        int p1 = brb.p1(0.09411765f, brb.v0(i, wqbVar));
        brb.p1(0.1254902f, brb.v0(i, wqbVar));
        this.e.setColor(p1);
        this.n = new n15[]{n15.c(context, wqbVar, m15.I, 2131749382), n15.c(context, wqbVar, m15.x, 2131749399), n15.c(context, wqbVar, m15.L, 2131749380)};
        int i2 = 0;
        while (true) {
            n15[] n15VarArr = this.n;
            if (i2 < n15VarArr.length) {
                this.a.addView(n15VarArr[i2], dve.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 25));
                i2++;
            } else {
                n15VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            n15[] n15VarArr = this.n;
            n15VarArr[i2].f(false, true);
            n15VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - hm.L(8.0f);
        Rect rect = this.c;
        rect.set(hm.U1(f / 3.0f, hm.L(8.0f), getMeasuredWidth() - hm.L(8.0f)), hm.L(8.0f), hm.U1((f + 1.0f) / 3.0f, hm.L(8.0f), getMeasuredWidth() - hm.L(8.0f)), measuredHeight);
        int L = hm.L(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -L;
        rect2.inset(i, i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override
    public final void X(float f, int i) {
    }
}
