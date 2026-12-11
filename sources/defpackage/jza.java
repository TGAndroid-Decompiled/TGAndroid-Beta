package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class jza extends z45 implements za4 {
    public static final int w = 0;
    public final ab4 f;
    public final ox9 h;
    public final y45[] n;
    public final ewb r;
    public int s;

    public jza(Context context, ewb ewbVar, ox9 ox9Var) {
        super(context);
        this.f = new ab4(0, this, r63.h, 1600L);
        this.h = ox9Var;
        this.r = ewbVar;
        int i = jwb.Ll;
        int r1 = jwb.r1(0.09411765f, jwb.w0(i, ewbVar));
        jwb.r1(0.1254902f, jwb.w0(i, ewbVar));
        this.e.setColor(r1);
        this.n = new y45[]{y45.c(context, ewbVar, x45.I, 2131749390), y45.c(context, ewbVar, x45.x, 2131749407), y45.c(context, ewbVar, x45.L, 2131749388)};
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.n;
            if (i2 < y45VarArr.length) {
                this.a.addView(y45VarArr[i2], b1f.l(1.0f, 0, -1));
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
        int measuredHeight = getMeasuredHeight() - am.M(8.0f);
        Rect rect = this.c;
        rect.set(am.X1(f / 3.0f, am.M(8.0f), getMeasuredWidth() - am.M(8.0f)), am.M(8.0f), am.X1((f + 1.0f) / 3.0f, am.M(8.0f), getMeasuredWidth() - am.M(8.0f)), measuredHeight);
        int M = am.M(this.b * 7.0f);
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        b();
        invalidate();
    }

    @Override
    public final void I(float f, int i) {
    }
}
