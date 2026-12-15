package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class lrb extends w4b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public lrb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        v4b v4bVar = new v4b(this.s);
        this.a = v4bVar;
        v4bVar.N = 106;
        int i = 0;
        v4bVar.L = false;
        v4bVar.G = false;
        v4bVar.J = true;
        v4bVar.H = true;
        v4bVar.I = false;
        v4bVar.m = true;
        v4bVar.h = true;
        if (this.w) {
            v4bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                v4b v4bVar2 = this.a;
                v4bVar2.l = new d32(this, (byte) 11);
                v4bVar2.r = (byte) 17;
                v4bVar2.s = (byte) 18;
                v4bVar2.t = (byte) 19;
                v4bVar2.P = vxb.A6;
                v4bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
