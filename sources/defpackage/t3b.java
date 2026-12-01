package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class t3b extends e0b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public t3b(Context context, int i, int i2) {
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
        d0b d0bVar = new d0b(this.s);
        this.a = d0bVar;
        d0bVar.N = 105;
        int i4 = 0;
        d0bVar.L = false;
        d0bVar.G = false;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.I = false;
        d0bVar.m = true;
        d0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            d0bVar.k = gl.M(24.0f);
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
                f = yn2.f(f2, i2, i3);
            } else {
                f = yn2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        d0b d0bVar2 = this.a;
        d0bVar2.l = new l22(this, (byte) 9);
        d0bVar2.r = (byte) 17;
        d0bVar2.s = (byte) 18;
        d0bVar2.t = (byte) 19;
        if (b == 2) {
            d0bVar2.M = true;
            d0bVar2.r = (byte) 9;
            d0bVar2.s = (byte) 11;
            d0bVar2.t = (byte) 13;
            d0bVar2.o = 1.6f;
            d0bVar2.x = (short) 1400;
            d0bVar2.y = (short) 1600;
            d0bVar2.K = true;
        }
        d0bVar2.P = etb.G6;
        d0bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
