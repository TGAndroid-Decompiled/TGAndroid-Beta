package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class eqb extends o3b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public eqb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        n3b n3bVar = new n3b(this.s);
        this.a = n3bVar;
        n3bVar.N = 106;
        int i = 0;
        n3bVar.L = false;
        n3bVar.G = false;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.I = false;
        n3bVar.m = true;
        n3bVar.h = true;
        if (this.w) {
            n3bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(vo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                n3b n3bVar2 = this.a;
                n3bVar2.l = new h32(this, (byte) 10);
                n3bVar2.r = (byte) 17;
                n3bVar2.s = (byte) 18;
                n3bVar2.t = (byte) 19;
                n3bVar2.P = nwb.G6;
                n3bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
