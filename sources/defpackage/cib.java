package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class cib extends neb {
    public Paint[] r;
    public final short s;
    public final byte w;

    public cib(Context context, int i, int i2) {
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
        meb mebVar = new meb(this.s);
        this.a = mebVar;
        mebVar.N = 105;
        int i4 = 0;
        mebVar.L = false;
        mebVar.G = false;
        mebVar.J = true;
        mebVar.H = true;
        mebVar.I = false;
        mebVar.m = true;
        mebVar.h = true;
        byte b = this.w;
        if (b == 1) {
            mebVar.k = an.M(24.0f);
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
                f = gr2.f(f2, i2, i3);
            } else {
                f = gr2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        meb mebVar2 = this.a;
        mebVar2.l = new v42(this, (byte) 10);
        mebVar2.r = (byte) 17;
        mebVar2.s = (byte) 18;
        mebVar2.t = (byte) 19;
        if (b == 2) {
            mebVar2.M = true;
            mebVar2.r = (byte) 9;
            mebVar2.s = (byte) 11;
            mebVar2.t = (byte) 13;
            mebVar2.o = 1.6f;
            mebVar2.x = (short) 1400;
            mebVar2.y = (short) 1600;
            mebVar2.K = true;
        }
        mebVar2.P = ord.A6;
        mebVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
