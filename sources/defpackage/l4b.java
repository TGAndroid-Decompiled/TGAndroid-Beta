package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class l4b extends w0b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public l4b(Context context, int i, int i2) {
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
        v0b v0bVar = new v0b(this.s);
        this.a = v0bVar;
        v0bVar.N = 105;
        int i4 = 0;
        v0bVar.L = false;
        v0bVar.G = false;
        v0bVar.J = true;
        v0bVar.H = true;
        v0bVar.I = false;
        v0bVar.m = true;
        v0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            v0bVar.k = ol.M(24.0f);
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
                f = lo2.f(f2, i2, i3);
            } else {
                f = lo2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        v0b v0bVar2 = this.a;
        v0bVar2.l = new y22(this, (byte) 9);
        v0bVar2.r = (byte) 17;
        v0bVar2.s = (byte) 18;
        v0bVar2.t = (byte) 19;
        if (b == 2) {
            v0bVar2.M = true;
            v0bVar2.r = (byte) 9;
            v0bVar2.s = (byte) 11;
            v0bVar2.t = (byte) 13;
            v0bVar2.o = 1.6f;
            v0bVar2.x = (short) 1400;
            v0bVar2.y = (short) 1600;
            v0bVar2.K = true;
        }
        v0bVar2.P = wtb.G6;
        v0bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
