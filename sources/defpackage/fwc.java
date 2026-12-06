package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class fwc {
    public final hm a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final suc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public fwc(TLRPC.User user, suc sucVar, int i) {
        this.k = sucVar;
        this.l = i;
        boolean e = wc6.e(512);
        long o = ijc.o(user);
        if (e && o != 0) {
            hm hmVar = new hm(i, 13, sucVar, false);
            this.a = hmVar;
            hmVar.j(o, false);
            hmVar.k(-16777216);
            hmVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new scb(this, sucVar, (byte) 6));
            this.e = ul.M(12.0f) + this.c;
            this.f = ul.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
            this.d = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new ewc(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        hm hmVar = this.a;
        if (hmVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, ul.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        hmVar.setBounds(i, i2, i + i3, i3 + i2);
        hmVar.w = this.m;
        hmVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        am amVar;
        hm hmVar = this.a;
        if (hmVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = hmVar.f[0];
                if ((drawable instanceof jm) && ((amVar = ((jm) drawable).k) == null || !amVar.C())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = ul.M(12.0f);
                } else {
                    i3 = -ul.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new n63(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new dwc(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(n63.f);
                ofInt.addUpdateListener(new dwc(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
