package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class bm8 extends FrameLayout {
    public final k2c a;
    public final o61 b;
    public final iw3 c;
    public mpc d;
    public long e;
    public float f;
    public gy4 h;
    public qmc n;
    public Runnable r;

    public bm8(Context context, rxb rxbVar, cn0 cn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, rxbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(fi6.M0(2131751164, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new ly5(this, (byte) 22));
        addView(aVar, x2f.e(-1, -2, 55));
        k2c k2cVar = new k2c(context, null, null, rxbVar, cn0Var);
        this.a = k2cVar;
        k2cVar.Y0 = true;
        addView(k2cVar, x2f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o61 o61Var = new o61(rxbVar, context, true);
        this.b = o61Var;
        o61Var.i(fi6.M0(2131751165, null), false, true);
        o61Var.f();
        addView(o61Var, x2f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        iw3 iw3Var = new iw3(context, fi6.M0(2131751166, null));
        this.c = iw3Var;
        iw3Var.setOnClickListener(new rx4(this, context, rxbVar, (byte) 17));
        addView(iw3Var, x2f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        k2cVar.setDelegate(new vt4(this));
    }

    public final void a(qu6 qu6Var, mpc mpcVar, rxb rxbVar) {
        int i;
        o61 o61Var = this.b;
        o61Var.a = rxbVar;
        o61Var.F = false;
        o61Var.updateColors();
        int i2 = qu6Var.F;
        if (i2 > 0 && (i = qu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = mpcVar;
        long j = qu6Var.d;
        if (j >= 0) {
            this.e = j;
            mpcVar.p0(j, false);
        } else {
            this.e = mpcVar.S();
        }
        String path = mpcVar.G.getPath();
        long U = mpcVar.U();
        o94 o94Var = mpcVar.d;
        o94Var.y1();
        this.a.o(false, path, U, o94Var.b0);
        long U2 = mpcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, mpcVar.U())));
        k2c k2cVar = this.a;
        k2cVar.setVideoLeft(max2);
        k2cVar.setVideoRight(max2 + max);
        k2cVar.a1 = 0L;
        k2cVar.b1 = U2;
        f2c f2cVar = k2cVar.h;
        if (f2cVar != null) {
            f2cVar.a(true);
        }
        k2cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(qmc qmcVar) {
        this.n = qmcVar;
    }
}
