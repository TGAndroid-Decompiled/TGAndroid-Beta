package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class mnb extends w0b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public mnb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        v0b v0bVar = new v0b(this.s);
        this.a = v0bVar;
        v0bVar.N = 106;
        int i = 0;
        v0bVar.L = false;
        v0bVar.G = false;
        v0bVar.J = true;
        v0bVar.H = true;
        v0bVar.I = false;
        v0bVar.m = true;
        v0bVar.h = true;
        if (this.w) {
            v0bVar.k = ol.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(lo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                v0b v0bVar2 = this.a;
                v0bVar2.l = new y22(this, (byte) 10);
                v0bVar2.r = (byte) 17;
                v0bVar2.s = (byte) 18;
                v0bVar2.t = (byte) 19;
                v0bVar2.P = wtb.G6;
                v0bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
