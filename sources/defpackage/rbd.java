package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class rbd {
    public final pn a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final dad k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public rbd(TLRPC.User user, dad dadVar, int i) {
        this.k = dadVar;
        this.l = i;
        boolean e = ol6.e(512);
        long o = uwc.o(user);
        if (e && o != 0) {
            pn pnVar = new pn(i, 13, dadVar, false);
            this.a = pnVar;
            pnVar.j(o, false);
            pnVar.k(-16777216);
            pnVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new rob(this, dadVar, (byte) 6));
            this.e = cn.M(12.0f) + this.c;
            this.f = cn.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
            this.d = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new qbd(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        pn pnVar = this.a;
        if (pnVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, cn.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        pnVar.setBounds(i, i2, i + i3, i3 + i2);
        pnVar.w = this.m;
        pnVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        in inVar;
        pn pnVar = this.a;
        if (pnVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = pnVar.f[0];
                if ((drawable instanceof rn) && ((inVar = ((rn) drawable).k) == null || !inVar.B())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = cn.M(12.0f);
                } else {
                    i3 = -cn.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new m93(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new pbd(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(m93.f);
                ofInt.addUpdateListener(new pbd(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
