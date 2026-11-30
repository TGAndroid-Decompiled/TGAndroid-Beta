package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class i1b extends sxa {
    public Paint[] r;
    public final short s;
    public final byte w;

    public i1b(Context context, int i, int i2) {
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
        rxa rxaVar = new rxa(this.s);
        this.a = rxaVar;
        rxaVar.N = 105;
        int i4 = 0;
        rxaVar.L = false;
        rxaVar.G = false;
        rxaVar.J = true;
        rxaVar.H = true;
        rxaVar.I = false;
        rxaVar.m = true;
        rxaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            rxaVar.k = gl.M(24.0f);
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
                f = en2.f(f2, i2, i3);
            } else {
                f = en2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        rxa rxaVar2 = this.a;
        rxaVar2.l = new u12(this, (byte) 9);
        rxaVar2.r = (byte) 17;
        rxaVar2.s = (byte) 18;
        rxaVar2.t = (byte) 19;
        if (b == 2) {
            rxaVar2.M = true;
            rxaVar2.r = (byte) 9;
            rxaVar2.s = (byte) 11;
            rxaVar2.t = (byte) 13;
            rxaVar2.o = 1.6f;
            rxaVar2.x = (short) 1400;
            rxaVar2.y = (short) 1600;
            rxaVar2.K = true;
        }
        rxaVar2.P = pqb.G6;
        rxaVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
