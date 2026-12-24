package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class d2d {
    public final om a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final p0d k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public d2d(TLRPC.User user, p0d p0dVar, int i) {
        this.k = p0dVar;
        this.l = i;
        boolean e = nf6.e(512);
        long o = moc.o(user);
        if (e && o != 0) {
            om omVar = new om(i, 13, p0dVar, false);
            this.a = omVar;
            omVar.j(o, false);
            omVar.k(-16777216);
            omVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new wgb(this, p0dVar, (byte) 6));
            this.e = bm.M(12.0f) + this.c;
            this.f = bm.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
            this.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new c2d(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        om omVar = this.a;
        if (omVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, bm.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        omVar.setBounds(i, i2, i + i3, i3 + i2);
        omVar.w = this.m;
        omVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        hm hmVar;
        om omVar = this.a;
        if (omVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = omVar.f[0];
                if ((drawable instanceof qm) && ((hmVar = ((qm) drawable).k) == null || !hmVar.B())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = bm.M(12.0f);
                } else {
                    i3 = -bm.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new a73(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new b2d(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(a73.f);
                ofInt.addUpdateListener(new b2d(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
