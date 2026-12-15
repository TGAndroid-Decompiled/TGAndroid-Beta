package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class em8 extends FrameLayout {
    public final s2c a;
    public final o61 b;
    public final kw3 c;
    public tpc d;
    public long e;
    public float f;
    public iy4 h;
    public xmc n;
    public Runnable r;

    public em8(Context context, yxb yxbVar, cn0 cn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, yxbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(hi6.M0(2131751164, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new ny5(this, (byte) 22));
        addView(aVar, h3f.e(-1, -2, 55));
        s2c s2cVar = new s2c(context, null, null, yxbVar, cn0Var);
        this.a = s2cVar;
        s2cVar.Y0 = true;
        addView(s2cVar, h3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o61 o61Var = new o61(yxbVar, context, true);
        this.b = o61Var;
        o61Var.i(hi6.M0(2131751165, null), false, true);
        o61Var.f();
        addView(o61Var, h3f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        kw3 kw3Var = new kw3(context, hi6.M0(2131751166, null));
        this.c = kw3Var;
        kw3Var.setOnClickListener(new tx4(this, context, yxbVar, (byte) 17));
        addView(kw3Var, h3f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        s2cVar.setDelegate(new xt4(this));
    }

    public final void a(tu6 tu6Var, tpc tpcVar, yxb yxbVar) {
        int i;
        o61 o61Var = this.b;
        o61Var.a = yxbVar;
        o61Var.F = false;
        o61Var.updateColors();
        int i2 = tu6Var.F;
        if (i2 > 0 && (i = tu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = tpcVar;
        long j = tu6Var.d;
        if (j >= 0) {
            this.e = j;
            tpcVar.p0(j, false);
        } else {
            this.e = tpcVar.S();
        }
        String path = tpcVar.G.getPath();
        long U = tpcVar.U();
        q94 q94Var = tpcVar.d;
        q94Var.y1();
        this.a.o(false, path, U, q94Var.b0);
        long U2 = tpcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, tpcVar.U())));
        s2c s2cVar = this.a;
        s2cVar.setVideoLeft(max2);
        s2cVar.setVideoRight(max2 + max);
        s2cVar.a1 = 0L;
        s2cVar.b1 = U2;
        n2c n2cVar = s2cVar.h;
        if (n2cVar != null) {
            n2cVar.a(true);
        }
        s2cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(xmc xmcVar) {
        this.n = xmcVar;
    }
}
