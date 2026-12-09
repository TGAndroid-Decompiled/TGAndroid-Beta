package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class pza extends z45 implements ab4 {
    public static final int w = 0;
    public final bb4 f;
    public final xx9 h;
    public final y45[] n;
    public final iwb r;
    public int s;

    public pza(Context context, iwb iwbVar, xx9 xx9Var) {
        super(context);
        this.f = new bb4(0, this, t63.h, 1600L);
        this.h = xx9Var;
        this.r = iwbVar;
        int i = nwb.Ll;
        int r1 = nwb.r1(0.09411765f, nwb.w0(i, iwbVar));
        nwb.r1(0.1254902f, nwb.w0(i, iwbVar));
        this.e.setColor(r1);
        this.n = new y45[]{y45.c(context, iwbVar, x45.I, 2131749398), y45.c(context, iwbVar, x45.x, 2131749415), y45.c(context, iwbVar, x45.L, 2131749396)};
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.n;
            if (i2 < y45VarArr.length) {
                this.a.addView(y45VarArr[i2], k1f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            } else {
                y45VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            y45[] y45VarArr = this.n;
            y45VarArr[i2].f(false, true);
            y45VarArr[i].f(true, true);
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        b();
        invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
