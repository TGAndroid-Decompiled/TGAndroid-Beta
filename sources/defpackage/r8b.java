package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class r8b extends c5b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public r8b(Context context, int i, int i2) {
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
        b5b b5bVar = new b5b(this.s);
        this.a = b5bVar;
        b5bVar.N = 105;
        int i4 = 0;
        b5bVar.L = false;
        b5bVar.G = false;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.I = false;
        b5bVar.m = true;
        b5bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            b5bVar.k = nm.M(24.0f);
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
                f = so2.f(f2, i2, i3);
            } else {
                f = so2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        b5b b5bVar2 = this.a;
        b5bVar2.l = new y22(this, (byte) 10);
        b5bVar2.r = (byte) 17;
        b5bVar2.s = (byte) 18;
        b5bVar2.t = (byte) 19;
        if (b == 2) {
            b5bVar2.M = true;
            b5bVar2.r = (byte) 9;
            b5bVar2.s = (byte) 11;
            b5bVar2.t = (byte) 13;
            b5bVar2.o = 1.6f;
            b5bVar2.x = (short) 1400;
            b5bVar2.y = (short) 1600;
            b5bVar2.K = true;
        }
        b5bVar2.P = yle.A6;
        b5bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
