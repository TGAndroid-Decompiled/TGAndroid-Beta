package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class epf {
    public final an a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final qnf k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public epf(k2d k2dVar, qnf qnfVar, int i) {
        this.k = qnfVar;
        this.l = i;
        boolean e = tuh.e(512);
        long o = faf.o(k2dVar);
        if (e && o != 0) {
            an anVar = new an(i, 13, qnfVar, false);
            this.a = anVar;
            anVar.j(o, false);
            anVar.k(-16777216);
            anVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new ueb(this, qnfVar, (byte) 6));
            this.e = nm.M(12.0f) + this.c;
            this.f = nm.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
            this.d = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new fkf(this, (byte) 7));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        an anVar = this.a;
        if (anVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, nm.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        anVar.setBounds(i, i2, i + i3, i3 + i2);
        anVar.w = this.m;
        anVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        tm tmVar;
        an anVar = this.a;
        if (anVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = anVar.f[0];
                if ((drawable instanceof cn) && ((tmVar = ((cn) drawable).k) == null || !tmVar.B())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = nm.M(12.0f);
                } else {
                    i3 = -nm.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new i63(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new dpf(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(i63.f);
                ofInt.addUpdateListener(new dpf(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
