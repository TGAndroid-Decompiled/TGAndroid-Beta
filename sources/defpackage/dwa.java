package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class dwa extends l25 implements z94 {
    public static final int w = 0;
    public final aa4 f;
    public final km9 h;
    public final k25[] n;
    public final ysb r;
    public int s;

    public dwa(Context context, ysb ysbVar, km9 km9Var) {
        super(context);
        this.f = new aa4(0, this, q53.h, 1600L);
        this.h = km9Var;
        this.r = ysbVar;
        int i = ctb.Nl;
        int p1 = ctb.p1(0.09411765f, ctb.v0(i, ysbVar));
        ctb.p1(0.1254902f, ctb.v0(i, ysbVar));
        this.e.setColor(p1);
        this.n = new k25[]{k25.c(context, ysbVar, j25.I, 2131749406), k25.c(context, ysbVar, j25.x, 2131749423), k25.c(context, ysbVar, j25.L, 2131749404)};
        int i2 = 0;
        while (true) {
            k25[] k25VarArr = this.n;
            if (i2 < k25VarArr.length) {
                this.a.addView(k25VarArr[i2], uxe.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 25));
                i2++;
            } else {
                k25VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            k25[] k25VarArr = this.n;
            k25VarArr[i2].f(false, true);
            k25VarArr[i].f(true, true);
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        b();
        invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
