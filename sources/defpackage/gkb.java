package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class gkb extends sxa {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public gkb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        rxa rxaVar = new rxa(this.s);
        this.a = rxaVar;
        rxaVar.N = 106;
        int i = 0;
        rxaVar.L = false;
        rxaVar.G = false;
        rxaVar.J = true;
        rxaVar.H = true;
        rxaVar.I = false;
        rxaVar.m = true;
        rxaVar.h = true;
        if (this.w) {
            rxaVar.k = gl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(en2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                rxa rxaVar2 = this.a;
                rxaVar2.l = new u12(this, (byte) 10);
                rxaVar2.r = (byte) 17;
                rxaVar2.s = (byte) 18;
                rxaVar2.t = (byte) 19;
                rxaVar2.P = pqb.G6;
                rxaVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
