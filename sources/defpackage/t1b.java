package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class t1b extends gya {
    public Paint[] r;
    public final short s;
    public final byte w;

    public t1b(Context context, int i, int i2) {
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
        fya fyaVar = new fya(this.s);
        this.a = fyaVar;
        fyaVar.N = 105;
        int i4 = 0;
        fyaVar.L = false;
        fyaVar.G = false;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.I = false;
        fyaVar.m = true;
        fyaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            fyaVar.k = pm.M(24.0f);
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
        fya fyaVar2 = this.a;
        fyaVar2.l = new u12(this, (byte) 10);
        fyaVar2.r = (byte) 17;
        fyaVar2.s = (byte) 18;
        fyaVar2.t = (byte) 19;
        if (b == 2) {
            fyaVar2.M = true;
            fyaVar2.r = (byte) 9;
            fyaVar2.s = (byte) 11;
            fyaVar2.t = (byte) 13;
            fyaVar2.o = 1.6f;
            fyaVar2.x = (short) 1400;
            fyaVar2.y = (short) 1600;
            fyaVar2.K = true;
        }
        fyaVar2.P = ave.A6;
        fyaVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
