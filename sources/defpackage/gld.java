package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class gld extends neb {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public gld(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        meb mebVar = new meb(this.s);
        this.a = mebVar;
        mebVar.N = 106;
        int i = 0;
        mebVar.L = false;
        mebVar.G = false;
        mebVar.J = true;
        mebVar.H = true;
        mebVar.I = false;
        mebVar.m = true;
        mebVar.h = true;
        if (this.w) {
            mebVar.k = an.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(gr2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                meb mebVar2 = this.a;
                mebVar2.l = new v42(this, (byte) 11);
                mebVar2.r = (byte) 17;
                mebVar2.s = (byte) 18;
                mebVar2.t = (byte) 19;
                mebVar2.P = ord.A6;
                mebVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
