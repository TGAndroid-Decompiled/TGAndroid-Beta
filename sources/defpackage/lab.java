package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class lab extends v6b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public lab(Context context, int i, int i2) {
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
        u6b u6bVar = new u6b(this.s);
        this.a = u6bVar;
        u6bVar.N = 105;
        int i4 = 0;
        u6bVar.L = false;
        u6bVar.G = false;
        u6bVar.J = true;
        u6bVar.H = true;
        u6bVar.I = false;
        u6bVar.m = true;
        u6bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            u6bVar.k = bm.M(24.0f);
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
                f = fp2.f(f2, i2, i3);
            } else {
                f = fp2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        u6b u6bVar2 = this.a;
        u6bVar2.l = new w22(this, (byte) 10);
        u6bVar2.r = (byte) 17;
        u6bVar2.s = (byte) 18;
        u6bVar2.t = (byte) 19;
        if (b == 2) {
            u6bVar2.M = true;
            u6bVar2.r = (byte) 9;
            u6bVar2.s = (byte) 11;
            u6bVar2.t = (byte) 13;
            u6bVar2.o = 1.6f;
            u6bVar2.x = (short) 1400;
            u6bVar2.y = (short) 1600;
            u6bVar2.K = true;
        }
        u6bVar2.P = p0c.A6;
        u6bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
