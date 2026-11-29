package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class o1b extends zxa {
    public Paint[] r;
    public final short s;
    public final byte w;

    public o1b(Context context, int i, int i2) {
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
        yxa yxaVar = new yxa(this.s);
        this.a = yxaVar;
        yxaVar.N = 105;
        int i4 = 0;
        yxaVar.L = false;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.I = false;
        yxaVar.m = true;
        yxaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            yxaVar.k = hm.L(24.0f);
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
                f = co2.f(f2, i2, i3);
            } else {
                f = co2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        yxa yxaVar2 = this.a;
        yxaVar2.l = new q22(this, (byte) 9);
        yxaVar2.r = (byte) 17;
        yxaVar2.s = (byte) 18;
        yxaVar2.t = (byte) 19;
        if (b == 2) {
            yxaVar2.M = true;
            yxaVar2.r = (byte) 9;
            yxaVar2.s = (byte) 11;
            yxaVar2.t = (byte) 13;
            yxaVar2.o = 1.6f;
            yxaVar2.x = (short) 1400;
            yxaVar2.y = (short) 1600;
            yxaVar2.K = true;
        }
        yxaVar2.P = brb.G6;
        yxaVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
