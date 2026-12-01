package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class s3b extends d0b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public s3b(Context context, int i, int i2) {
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
        c0b c0bVar = new c0b(this.s);
        this.a = c0bVar;
        c0bVar.N = 105;
        int i4 = 0;
        c0bVar.L = false;
        c0bVar.G = false;
        c0bVar.J = true;
        c0bVar.H = true;
        c0bVar.I = false;
        c0bVar.m = true;
        c0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            c0bVar.k = gl.M(24.0f);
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
        c0b c0bVar2 = this.a;
        c0bVar2.l = new l22(this, (byte) 9);
        c0bVar2.r = (byte) 17;
        c0bVar2.s = (byte) 18;
        c0bVar2.t = (byte) 19;
        if (b == 2) {
            c0bVar2.M = true;
            c0bVar2.r = (byte) 9;
            c0bVar2.s = (byte) 11;
            c0bVar2.t = (byte) 13;
            c0bVar2.o = 1.6f;
            c0bVar2.x = (short) 1400;
            c0bVar2.y = (short) 1600;
            c0bVar2.K = true;
        }
        c0bVar2.P = ctb.G6;
        c0bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
