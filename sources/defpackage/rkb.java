package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class rkb extends zxa {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public rkb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        yxa yxaVar = new yxa(this.s);
        this.a = yxaVar;
        yxaVar.N = 106;
        int i = 0;
        yxaVar.L = false;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.I = false;
        yxaVar.m = true;
        yxaVar.h = true;
        if (this.w) {
            yxaVar.k = hm.L(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(co2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                yxa yxaVar2 = this.a;
                yxaVar2.l = new q22(this, (byte) 10);
                yxaVar2.r = (byte) 17;
                yxaVar2.s = (byte) 18;
                yxaVar2.t = (byte) 19;
                yxaVar2.P = brb.G6;
                yxaVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
