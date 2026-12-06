package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class h6b extends t2b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public h6b(Context context, int i, int i2) {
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
        s2b s2bVar = new s2b(this.s);
        this.a = s2bVar;
        s2bVar.N = 105;
        int i4 = 0;
        s2bVar.L = false;
        s2bVar.G = false;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.I = false;
        s2bVar.m = true;
        s2bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            s2bVar.k = ul.M(24.0f);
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
                f = qo2.f(f2, i2, i3);
            } else {
                f = qo2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        s2b s2bVar2 = this.a;
        s2bVar2.l = new d32(this, (byte) 9);
        s2bVar2.r = (byte) 17;
        s2bVar2.s = (byte) 18;
        s2bVar2.t = (byte) 19;
        if (b == 2) {
            s2bVar2.M = true;
            s2bVar2.r = (byte) 9;
            s2bVar2.s = (byte) 11;
            s2bVar2.t = (byte) 13;
            s2bVar2.o = 1.6f;
            s2bVar2.x = (short) 1400;
            s2bVar2.y = (short) 1600;
            s2bVar2.K = true;
        }
        s2bVar2.P = svb.G6;
        s2bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
