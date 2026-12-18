package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class lgb extends wcb {
    public Paint[] r;
    public final short s;
    public final byte w;

    public lgb(Context context, int i, int i2) {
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
        vcb vcbVar = new vcb(this.s);
        this.a = vcbVar;
        vcbVar.N = 105;
        int i4 = 0;
        vcbVar.L = false;
        vcbVar.G = false;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.I = false;
        vcbVar.m = true;
        vcbVar.h = true;
        byte b = this.w;
        if (b == 1) {
            vcbVar.k = cm.M(24.0f);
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
                f = lq2.f(f2, i2, i3);
            } else {
                f = lq2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        vcb vcbVar2 = this.a;
        vcbVar2.l = new f42(this, (byte) 10);
        vcbVar2.r = (byte) 17;
        vcbVar2.s = (byte) 18;
        vcbVar2.t = (byte) 19;
        if (b == 2) {
            vcbVar2.M = true;
            vcbVar2.r = (byte) 9;
            vcbVar2.s = (byte) 11;
            vcbVar2.t = (byte) 13;
            vcbVar2.o = 1.6f;
            vcbVar2.x = (short) 1400;
            vcbVar2.y = (short) 1600;
            vcbVar2.K = true;
        }
        vcbVar2.P = j6c.A6;
        vcbVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
