package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class b2c extends teb {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public b2c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        seb sebVar = new seb(this.s);
        this.a = sebVar;
        sebVar.N = 106;
        int i = 0;
        sebVar.L = false;
        sebVar.G = false;
        sebVar.J = true;
        sebVar.H = true;
        sebVar.I = false;
        sebVar.m = true;
        sebVar.h = true;
        if (this.w) {
            sebVar.k = cn.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(or2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                seb sebVar2 = this.a;
                sebVar2.l = new c52(this, (byte) 11);
                sebVar2.r = (byte) 17;
                sebVar2.s = (byte) 18;
                sebVar2.t = (byte) 19;
                sebVar2.P = l8c.A6;
                sebVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
