package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class v0c extends udb {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public v0c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        tdb tdbVar = new tdb(this.s);
        this.a = tdbVar;
        tdbVar.N = 106;
        int i = 0;
        tdbVar.L = false;
        tdbVar.G = false;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.I = false;
        tdbVar.m = true;
        tdbVar.h = true;
        if (this.w) {
            tdbVar.k = cn.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(mr2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                tdb tdbVar2 = this.a;
                tdbVar2.l = new a52(this, (byte) 11);
                tdbVar2.r = (byte) 17;
                tdbVar2.s = (byte) 18;
                tdbVar2.t = (byte) 19;
                tdbVar2.P = d7c.A6;
                tdbVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
