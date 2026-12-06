package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class ipb extends t2b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public ipb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        s2b s2bVar = new s2b(this.s);
        this.a = s2bVar;
        s2bVar.N = 106;
        int i = 0;
        s2bVar.L = false;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.I = false;
        s2bVar.m = true;
        s2bVar.h = true;
        if (this.w) {
            s2bVar.k = ul.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(qo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                s2b s2bVar2 = this.a;
                s2bVar2.l = new d32(this, (byte) 10);
                s2bVar2.r = (byte) 17;
                s2bVar2.s = (byte) 18;
                s2bVar2.t = (byte) 19;
                s2bVar2.P = svb.G6;
                s2bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
