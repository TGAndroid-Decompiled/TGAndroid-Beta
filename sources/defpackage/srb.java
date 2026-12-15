package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class srb extends z4b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public srb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        y4b y4bVar = new y4b(this.s);
        this.a = y4bVar;
        y4bVar.N = 106;
        int i = 0;
        y4bVar.L = false;
        y4bVar.G = false;
        y4bVar.J = true;
        y4bVar.H = true;
        y4bVar.I = false;
        y4bVar.m = true;
        y4bVar.h = true;
        if (this.w) {
            y4bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                y4b y4bVar2 = this.a;
                y4bVar2.l = new d32(this, (byte) 11);
                y4bVar2.r = (byte) 17;
                y4bVar2.s = (byte) 18;
                y4bVar2.t = (byte) 19;
                y4bVar2.P = cyb.A6;
                y4bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
