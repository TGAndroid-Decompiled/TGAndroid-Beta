package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class jsc {
    public final ul a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final wqc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public jsc(TLRPC.User user, wqc wqcVar, int i) {
        this.k = wqcVar;
        this.l = i;
        boolean e = oa6.e(512);
        long o = jfc.o(user);
        if (e && o != 0) {
            ul ulVar = new ul(i, 13, wqcVar, false);
            this.a = ulVar;
            ulVar.j(o, false);
            ulVar.k(-16777216);
            ulVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new fqc(this, wqcVar, (byte) 3));
            this.e = hl.M(12.0f) + this.c;
            this.f = hl.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
            this.d = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new isc(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        ul ulVar = this.a;
        if (ulVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, hl.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        ulVar.setBounds(i, i2, i + i3, i3 + i2);
        ulVar.w = this.m;
        ulVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        nl nlVar;
        ul ulVar = this.a;
        if (ulVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = ulVar.f[0];
                if ((drawable instanceof wl) && ((nlVar = ((wl) drawable).k) == null || !nlVar.C())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = hl.M(12.0f);
                } else {
                    i3 = -hl.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new v43(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new hsc(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(v43.f);
                ofInt.addUpdateListener(new hsc(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
