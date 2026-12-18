package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class f9d {
    public final pm a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final r7d k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public f9d(TLRPC.User user, r7d r7dVar, int i) {
        this.k = r7dVar;
        this.l = i;
        boolean e = fk6.e(512);
        long o = muc.o(user);
        if (e && o != 0) {
            pm pmVar = new pm(i, 13, r7dVar, false);
            this.a = pmVar;
            pmVar.j(o, false);
            pmVar.k(-16777216);
            pmVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new umb(this, r7dVar, (byte) 6));
            this.e = cm.M(12.0f) + this.c;
            this.f = cm.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = cm.M(12.0f) + secureRandom.nextInt(cm.M(16.0f));
            this.d = cm.M(12.0f) + secureRandom.nextInt(cm.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new e9d(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        pm pmVar = this.a;
        if (pmVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, cm.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        pmVar.setBounds(i, i2, i + i3, i3 + i2);
        pmVar.w = this.m;
        pmVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        im imVar;
        pm pmVar = this.a;
        if (pmVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = pmVar.f[0];
                if ((drawable instanceof rm) && ((imVar = ((rm) drawable).k) == null || !imVar.B())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = cm.M(12.0f);
                } else {
                    i3 = -cm.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new i83(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new d9d(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(i83.f);
                ofInt.addUpdateListener(new d9d(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
