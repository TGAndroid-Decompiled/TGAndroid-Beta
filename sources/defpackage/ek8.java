package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ek8 extends FrameLayout {
    public final e0c a;
    public final g61 b;
    public final sv3 c;
    public inc d;
    public long e;
    public float f;
    public qx4 h;
    public mkc n;
    public Runnable r;

    public ek8(Context context, nvb nvbVar, wm0 wm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, nvbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(fg6.M0(2131751163, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new mw5(this, (byte) 22));
        addView(aVar, n0f.e(-1, -2, 55));
        e0c e0cVar = new e0c(context, null, null, nvbVar, wm0Var);
        this.a = e0cVar;
        e0cVar.Y0 = true;
        addView(e0cVar, n0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        g61 g61Var = new g61(nvbVar, context, true);
        this.b = g61Var;
        g61Var.i(fg6.M0(2131751164, null), false, true);
        g61Var.f();
        addView(g61Var, n0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        sv3 sv3Var = new sv3(context, fg6.M0(2131751165, null));
        this.c = sv3Var;
        sv3Var.setOnClickListener(new j05(this, context, nvbVar, (byte) 16));
        addView(sv3Var, n0f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        e0cVar.setDelegate(new et4(this));
    }

    public final void a(ct6 ct6Var, inc incVar, nvb nvbVar) {
        int i;
        g61 g61Var = this.b;
        g61Var.a = nvbVar;
        g61Var.F = false;
        g61Var.updateColors();
        int i2 = ct6Var.F;
        if (i2 > 0 && (i = ct6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = incVar;
        long j = ct6Var.d;
        if (j >= 0) {
            this.e = j;
            incVar.p0(j, false);
        } else {
            this.e = incVar.S();
        }
        String path = incVar.G.getPath();
        long U = incVar.U();
        x84 x84Var = incVar.d;
        x84Var.y1();
        this.a.o(false, path, U, x84Var.b0);
        long U2 = incVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, incVar.U())));
        e0c e0cVar = this.a;
        e0cVar.setVideoLeft(max2);
        e0cVar.setVideoRight(max2 + max);
        e0cVar.a1 = 0L;
        e0cVar.b1 = U2;
        zzb zzbVar = e0cVar.h;
        if (zzbVar != null) {
            zzbVar.a(true);
        }
        e0cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(mkc mkcVar) {
        this.n = mkcVar;
    }
}
