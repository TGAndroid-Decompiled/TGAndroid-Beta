package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class fm8 extends FrameLayout {
    public final u2c a;
    public final o61 b;
    public final lw3 c;
    public vpc d;
    public long e;
    public float f;
    public jy4 h;
    public zmc n;
    public Runnable r;

    public fm8(Context context, ayb aybVar, cn0 cn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, aybVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(ii6.M0(2131751164, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new oy5(this, (byte) 22));
        addView(aVar, j3f.e(-1, -2, 55));
        u2c u2cVar = new u2c(context, null, null, aybVar, cn0Var);
        this.a = u2cVar;
        u2cVar.Y0 = true;
        addView(u2cVar, j3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o61 o61Var = new o61(aybVar, context, true);
        this.b = o61Var;
        o61Var.i(ii6.M0(2131751165, null), false, true);
        o61Var.f();
        addView(o61Var, j3f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        lw3 lw3Var = new lw3(context, ii6.M0(2131751166, null));
        this.c = lw3Var;
        lw3Var.setOnClickListener(new ux4(this, context, aybVar, (byte) 17));
        addView(lw3Var, j3f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        u2cVar.setDelegate(new yt4(this));
    }

    public final void a(uu6 uu6Var, vpc vpcVar, ayb aybVar) {
        int i;
        o61 o61Var = this.b;
        o61Var.a = aybVar;
        o61Var.F = false;
        o61Var.updateColors();
        int i2 = uu6Var.F;
        if (i2 > 0 && (i = uu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = vpcVar;
        long j = uu6Var.d;
        if (j >= 0) {
            this.e = j;
            vpcVar.p0(j, false);
        } else {
            this.e = vpcVar.S();
        }
        String path = vpcVar.G.getPath();
        long U = vpcVar.U();
        r94 r94Var = vpcVar.d;
        r94Var.y1();
        this.a.o(false, path, U, r94Var.b0);
        long U2 = vpcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, vpcVar.U())));
        u2c u2cVar = this.a;
        u2cVar.setVideoLeft(max2);
        u2cVar.setVideoRight(max2 + max);
        u2cVar.a1 = 0L;
        u2cVar.b1 = U2;
        p2c p2cVar = u2cVar.h;
        if (p2cVar != null) {
            p2cVar.a(true);
        }
        u2cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(zmc zmcVar) {
        this.n = zmcVar;
    }
}
