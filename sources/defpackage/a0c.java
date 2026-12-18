package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class a0c extends wcb {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public a0c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        vcb vcbVar = new vcb(this.s);
        this.a = vcbVar;
        vcbVar.N = 106;
        int i = 0;
        vcbVar.L = false;
        vcbVar.G = false;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.I = false;
        vcbVar.m = true;
        vcbVar.h = true;
        if (this.w) {
            vcbVar.k = cm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(lq2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                vcb vcbVar2 = this.a;
                vcbVar2.l = new f42(this, (byte) 11);
                vcbVar2.r = (byte) 17;
                vcbVar2.s = (byte) 18;
                vcbVar2.t = (byte) 19;
                vcbVar2.P = j6c.A6;
                vcbVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
