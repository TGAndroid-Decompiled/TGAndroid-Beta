package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class rta extends s05 implements b94 {
    public static final int w = 0;
    public final c94 f;
    public final ak9 h;
    public final r05[] n;
    public final kqb r;
    public int s;

    public rta(Context context, kqb kqbVar, ak9 ak9Var) {
        super(context);
        this.f = new c94(0, this, t43.h, 1600L);
        this.h = ak9Var;
        this.r = kqbVar;
        int i = pqb.Nl;
        int p1 = pqb.p1(0.09411765f, pqb.v0(i, kqbVar));
        pqb.p1(0.1254902f, pqb.v0(i, kqbVar));
        this.e.setColor(p1);
        this.n = new r05[]{r05.c(context, kqbVar, q05.I, 2131749406), r05.c(context, kqbVar, q05.x, 2131749423), r05.c(context, kqbVar, q05.L, 2131749404)};
        int i2 = 0;
        while (true) {
            r05[] r05VarArr = this.n;
            if (i2 < r05VarArr.length) {
                this.a.addView(r05VarArr[i2], que.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 25));
                i2++;
            } else {
                r05VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            r05[] r05VarArr = this.n;
            r05VarArr[i2].f(false, true);
            r05VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - gl.M(8.0f);
        Rect rect = this.c;
        rect.set(gl.V1(f / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f)), gl.M(8.0f), gl.V1((f + 1.0f) / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f)), measuredHeight);
        int M = gl.M(this.b * 7.0f);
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
    public final void t(int i, float f, float f2, c94 c94Var) {
        b();
        invalidate();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
