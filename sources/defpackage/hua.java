package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class hua extends o45 implements ka4 {
    public static final int w = 0;
    public final la4 f;
    public final pk9 h;
    public final n45[] n;
    public final wue r;
    public int s;

    public hua(Context context, wue wueVar, pk9 pk9Var) {
        super(context);
        this.f = new la4(0, this, t43.h, 1600L);
        this.h = pk9Var;
        this.r = wueVar;
        int i = ave.Fl;
        int q1 = ave.q1(0.09411765f, ave.u0(i, wueVar));
        ave.q1(0.1254902f, ave.u0(i, wueVar));
        this.e.setColor(q1);
        this.n = new n45[]{n45.c(context, wueVar, m45.L, 2131749314), n45.c(context, wueVar, m45.x, 2131749331), n45.c(context, wueVar, m45.O, 2131749312)};
        int i2 = 0;
        while (true) {
            n45[] n45VarArr = this.n;
            if (i2 < n45VarArr.length) {
                this.a.addView(n45VarArr[i2], g2i.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            } else {
                n45VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            n45[] n45VarArr = this.n;
            n45VarArr[i2].f(false, true);
            n45VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - pm.M(8.0f);
        Rect rect = this.c;
        rect.set(pm.Y1(f / 3.0f, pm.M(8.0f), getMeasuredWidth() - pm.M(8.0f)), pm.M(8.0f), pm.Y1((f + 1.0f) / 3.0f, pm.M(8.0f), getMeasuredWidth() - pm.M(8.0f)), measuredHeight);
        int M = pm.M(this.b * 7.0f);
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
    public final void G0(float f, int i) {
    }
}
