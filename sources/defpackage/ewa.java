package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class ewa extends k25 implements y94 {
    public static final int w = 0;
    public final z94 f;
    public final lm9 h;
    public final j25[] n;
    public final atb r;
    public int s;

    public ewa(Context context, atb atbVar, lm9 lm9Var) {
        super(context);
        this.f = new z94(0, this, q53.h, 1600L);
        this.h = lm9Var;
        this.r = atbVar;
        int i = etb.Nl;
        int p1 = etb.p1(0.09411765f, etb.v0(i, atbVar));
        etb.p1(0.1254902f, etb.v0(i, atbVar));
        this.e.setColor(p1);
        this.n = new j25[]{j25.c(context, atbVar, i25.I, 2131749406), j25.c(context, atbVar, i25.x, 2131749423), j25.c(context, atbVar, i25.L, 2131749404)};
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.n;
            if (i2 < j25VarArr.length) {
                this.a.addView(j25VarArr[i2], vxe.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 26));
                i2++;
            } else {
                j25VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            j25[] j25VarArr = this.n;
            j25VarArr[i2].f(false, true);
            j25VarArr[i].f(true, true);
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
    public final void v(int i, float f, float f2, z94 z94Var) {
        b();
        invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
