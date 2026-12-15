package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class p8b extends a5b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public p8b(Context context, int i, int i2) {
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
        z4b z4bVar = new z4b(this.s);
        this.a = z4bVar;
        z4bVar.N = 105;
        int i4 = 0;
        z4bVar.L = false;
        z4bVar.G = false;
        z4bVar.J = true;
        z4bVar.H = true;
        z4bVar.I = false;
        z4bVar.m = true;
        z4bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            z4bVar.k = bm.M(24.0f);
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
                f = hp2.f(f2, i2, i3);
            } else {
                f = hp2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        z4b z4bVar2 = this.a;
        z4bVar2.l = new d32(this, (byte) 10);
        z4bVar2.r = (byte) 17;
        z4bVar2.s = (byte) 18;
        z4bVar2.t = (byte) 19;
        if (b == 2) {
            z4bVar2.M = true;
            z4bVar2.r = (byte) 9;
            z4bVar2.s = (byte) 11;
            z4bVar2.t = (byte) 13;
            z4bVar2.o = 1.6f;
            z4bVar2.x = (short) 1400;
            z4bVar2.y = (short) 1600;
            z4bVar2.K = true;
        }
        z4bVar2.P = eyb.A6;
        z4bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
