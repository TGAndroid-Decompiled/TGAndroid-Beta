package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class hm8 extends FrameLayout {
    public final w2c a;
    public final o61 b;
    public final lw3 c;
    public xpc d;
    public long e;
    public float f;
    public ly4 h;
    public cnc n;
    public Runnable r;

    public hm8(Context context, cyb cybVar, cn0 cn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, cybVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(ki6.M0(2131751164, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new qy5(this, (byte) 22));
        addView(aVar, l3f.e(-1, -2, 55));
        w2c w2cVar = new w2c(context, null, null, cybVar, cn0Var);
        this.a = w2cVar;
        w2cVar.Y0 = true;
        addView(w2cVar, l3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o61 o61Var = new o61(cybVar, context, true);
        this.b = o61Var;
        o61Var.i(ki6.M0(2131751165, null), false, true);
        o61Var.f();
        addView(o61Var, l3f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        lw3 lw3Var = new lw3(context, ki6.M0(2131751166, null));
        this.c = lw3Var;
        lw3Var.setOnClickListener(new wx4(this, context, cybVar, (byte) 17));
        addView(lw3Var, l3f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        w2cVar.setDelegate(new yt4(this));
    }

    public final void a(wu6 wu6Var, xpc xpcVar, cyb cybVar) {
        int i;
        o61 o61Var = this.b;
        o61Var.a = cybVar;
        o61Var.F = false;
        o61Var.updateColors();
        int i2 = wu6Var.F;
        if (i2 > 0 && (i = wu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = xpcVar;
        long j = wu6Var.d;
        if (j >= 0) {
            this.e = j;
            xpcVar.p0(j, false);
        } else {
            this.e = xpcVar.S();
        }
        String path = xpcVar.G.getPath();
        long U = xpcVar.U();
        r94 r94Var = xpcVar.d;
        r94Var.y1();
        this.a.o(false, path, U, r94Var.b0);
        long U2 = xpcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, xpcVar.U())));
        w2c w2cVar = this.a;
        w2cVar.setVideoLeft(max2);
        w2cVar.setVideoRight(max2 + max);
        w2cVar.a1 = 0L;
        w2cVar.b1 = U2;
        r2c r2cVar = w2cVar.h;
        if (r2cVar != null) {
            r2cVar.a(true);
        }
        w2cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(cnc cncVar) {
        this.n = cncVar;
    }
}
