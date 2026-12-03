package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class iuc {
    public final bm a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final vsc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public iuc(TLRPC.User user, vsc vscVar, int i) {
        this.k = vscVar;
        this.l = i;
        boolean e = fc6.e(512);
        long o = lhc.o(user);
        if (e && o != 0) {
            bm bmVar = new bm(i, 13, vscVar, false);
            this.a = bmVar;
            bmVar.j(o, false);
            bmVar.k(-16777216);
            bmVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new zoc(this, vscVar, (byte) 4));
            this.e = ol.M(12.0f) + this.c;
            this.f = ol.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
            this.d = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new huc(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        bm bmVar = this.a;
        if (bmVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, ol.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        bmVar.setBounds(i, i2, i + i3, i3 + i2);
        bmVar.w = this.m;
        bmVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        ul ulVar;
        bm bmVar = this.a;
        if (bmVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = bmVar.f[0];
                if ((drawable instanceof dm) && ((ulVar = ((dm) drawable).k) == null || !ulVar.C())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = ol.M(12.0f);
                } else {
                    i3 = -ol.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new j63(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new guc(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(j63.f);
                ofInt.addUpdateListener(new guc(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
