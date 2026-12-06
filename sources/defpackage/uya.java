package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class uya extends u35 implements wa4 {
    public static final int w = 0;
    public final xa4 f;
    public final ax9 h;
    public final t35[] n;
    public final nvb r;
    public int s;

    public uya(Context context, nvb nvbVar, ax9 ax9Var) {
        super(context);
        this.f = new xa4(0, this, n63.h, 1600L);
        this.h = ax9Var;
        this.r = nvbVar;
        int i = svb.Ll;
        int r1 = svb.r1(0.09411765f, svb.w0(i, nvbVar));
        svb.r1(0.1254902f, svb.w0(i, nvbVar));
        this.e.setColor(r1);
        this.n = new t35[]{t35.c(context, nvbVar, s35.I, 2131749407), t35.c(context, nvbVar, s35.x, 2131749424), t35.c(context, nvbVar, s35.L, 2131749405)};
        int i2 = 0;
        while (true) {
            t35[] t35VarArr = this.n;
            if (i2 < t35VarArr.length) {
                this.a.addView(t35VarArr[i2], n0f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            } else {
                t35VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            t35[] t35VarArr = this.n;
            t35VarArr[i2].f(false, true);
            t35VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - ul.M(8.0f);
        Rect rect = this.c;
        rect.set(ul.W1(f / 3.0f, ul.M(8.0f), getMeasuredWidth() - ul.M(8.0f)), ul.M(8.0f), ul.W1((f + 1.0f) / 3.0f, ul.M(8.0f), getMeasuredWidth() - ul.M(8.0f)), measuredHeight);
        int M = ul.M(this.b * 7.0f);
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
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        b();
        invalidate();
    }

    @Override
    public final void J(float f, int i) {
    }
}
