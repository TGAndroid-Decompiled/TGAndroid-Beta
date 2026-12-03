package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class nnb extends x0b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public nnb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        w0b w0bVar = new w0b(this.s);
        this.a = w0bVar;
        w0bVar.N = 106;
        int i = 0;
        w0bVar.L = false;
        w0bVar.G = false;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.I = false;
        w0bVar.m = true;
        w0bVar.h = true;
        if (this.w) {
            w0bVar.k = pl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(mo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                w0b w0bVar2 = this.a;
                w0bVar2.l = new z22(this, (byte) 10);
                w0bVar2.r = (byte) 17;
                w0bVar2.s = (byte) 18;
                w0bVar2.t = (byte) 19;
                w0bVar2.P = wtb.G6;
                w0bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
