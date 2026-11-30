package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class olb extends zya {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public olb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        yya yyaVar = new yya(this.s);
        this.a = yyaVar;
        yyaVar.N = 106;
        int i = 0;
        yyaVar.L = false;
        yyaVar.G = false;
        yyaVar.J = true;
        yyaVar.H = true;
        yyaVar.I = false;
        yyaVar.m = true;
        yyaVar.h = true;
        if (this.w) {
            yyaVar.k = hl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(fn2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                yya yyaVar2 = this.a;
                yyaVar2.l = new u12(this, (byte) 10);
                yyaVar2.r = (byte) 17;
                yyaVar2.s = (byte) 18;
                yyaVar2.t = (byte) 19;
                yyaVar2.P = xrb.G6;
                yyaVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
