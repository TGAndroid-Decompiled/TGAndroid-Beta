package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class s8b extends ga5 implements df4 {
    public static final int w = 0;
    public final ef4 f;
    public final nx9 h;
    public final fa5[] n;
    public final f6c r;
    public int s;

    public s8b(Context context, f6c f6cVar, nx9 nx9Var) {
        super(context);
        this.f = new ef4(0, this, i83.h, 1600L);
        this.h = nx9Var;
        this.r = f6cVar;
        int i = j6c.Fl;
        int p1 = j6c.p1(0.09411765f, j6c.u0(i, f6cVar));
        j6c.p1(0.1254902f, j6c.u0(i, f6cVar));
        this.e.setColor(p1);
        this.n = new fa5[]{fa5.c(context, f6cVar, ea5.L, 2131749357), fa5.c(context, f6cVar, ea5.x, 2131749374), fa5.c(context, f6cVar, ea5.O, 2131749355)};
        int i2 = 0;
        while (true) {
            fa5[] fa5VarArr = this.n;
            if (i2 < fa5VarArr.length) {
                this.a.addView(fa5VarArr[i2], zdf.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            } else {
                fa5VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            fa5[] fa5VarArr = this.n;
            fa5VarArr[i2].f(false, true);
            fa5VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - cm.M(8.0f);
        Rect rect = this.c;
        rect.set(cm.X1(f / 3.0f, cm.M(8.0f), getMeasuredWidth() - cm.M(8.0f)), cm.M(8.0f), cm.X1((f + 1.0f) / 3.0f, cm.M(8.0f), getMeasuredWidth() - cm.M(8.0f)), measuredHeight);
        int M = cm.M(this.b * 7.0f);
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
    public final void z0(float f, int i) {
    }
}
