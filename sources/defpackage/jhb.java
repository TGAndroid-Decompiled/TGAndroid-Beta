package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class jhb extends udb {
    public Paint[] r;
    public final short s;
    public final byte w;

    public jhb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        int i;
        int f;
        float f2;
        int i2;
        int i3;
        tdb tdbVar = new tdb(this.s);
        this.a = tdbVar;
        tdbVar.N = 105;
        int i4 = 0;
        tdbVar.L = false;
        tdbVar.G = false;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.I = false;
        tdbVar.m = true;
        tdbVar.h = true;
        byte b = this.w;
        if (b == 1) {
            tdbVar.k = cn.M(24.0f);
        }
        if (b == 2) {
            i = 40;
        } else {
            i = 20;
        }
        this.r = new Paint[i];
        while (true) {
            Paint[] paintArr = this.r;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            if (b == 2) {
                if (i4 >= 20) {
                    f2 = (i4 - 20) / 19.0f;
                    i2 = -1005568;
                    i3 = -2062336;
                } else if (i4 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i4 / 19.0f;
                    i2 = -10645;
                    i3 = -20165;
                }
                f = mr2.f(f2, i2, i3);
            } else {
                f = mr2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        tdb tdbVar2 = this.a;
        tdbVar2.l = new a52(this, (byte) 10);
        tdbVar2.r = (byte) 17;
        tdbVar2.s = (byte) 18;
        tdbVar2.t = (byte) 19;
        if (b == 2) {
            tdbVar2.M = true;
            tdbVar2.r = (byte) 9;
            tdbVar2.s = (byte) 11;
            tdbVar2.t = (byte) 13;
            tdbVar2.o = 1.6f;
            tdbVar2.x = (short) 1400;
            tdbVar2.y = (short) 1600;
            tdbVar2.K = true;
        }
        tdbVar2.P = d7c.A6;
        tdbVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
