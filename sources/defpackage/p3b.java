package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class p3b extends a0b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public p3b(Context context, int i, int i2) {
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
        zza zzaVar = new zza(this.s);
        this.a = zzaVar;
        zzaVar.N = 105;
        int i4 = 0;
        zzaVar.L = false;
        zzaVar.G = false;
        zzaVar.J = true;
        zzaVar.H = true;
        zzaVar.I = false;
        zzaVar.m = true;
        zzaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            zzaVar.k = gl.M(24.0f);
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
        zza zzaVar2 = this.a;
        zzaVar2.l = new l22(this, (byte) 9);
        zzaVar2.r = (byte) 17;
        zzaVar2.s = (byte) 18;
        zzaVar2.t = (byte) 19;
        if (b == 2) {
            zzaVar2.M = true;
            zzaVar2.r = (byte) 9;
            zzaVar2.s = (byte) 11;
            zzaVar2.t = (byte) 13;
            zzaVar2.o = 1.6f;
            zzaVar2.x = (short) 1400;
            zzaVar2.y = (short) 1600;
            zzaVar2.K = true;
        }
        zzaVar2.P = zsb.G6;
        zzaVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
