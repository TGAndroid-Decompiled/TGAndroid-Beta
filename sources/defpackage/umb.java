package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class umb extends e0b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public umb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        d0b d0bVar = new d0b(this.s);
        this.a = d0bVar;
        d0bVar.N = 106;
        int i = 0;
        d0bVar.L = false;
        d0bVar.G = false;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.I = false;
        d0bVar.m = true;
        d0bVar.h = true;
        if (this.w) {
            d0bVar.k = gl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(yn2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                d0b d0bVar2 = this.a;
                d0bVar2.l = new l22(this, (byte) 10);
                d0bVar2.r = (byte) 17;
                d0bVar2.s = (byte) 18;
                d0bVar2.t = (byte) 19;
                d0bVar2.P = etb.G6;
                d0bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
