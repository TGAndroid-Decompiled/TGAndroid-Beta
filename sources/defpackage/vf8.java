package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class vf8 extends FrameLayout {
    public final mvb a;
    public final c61 b;
    public final tu3 c;
    public mic d;
    public long e;
    public float f;
    public kv4 h;
    public rfc n;
    public Runnable r;

    public vf8(Context context, wqb wqbVar, tm0 tm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, wqbVar);
        aVar.setBackButtonImage(2131231244);
        aVar.setTitle(nd6.M0(2131751138, null));
        aVar.I(-1, false);
        aVar.H(587202559, false);
        aVar.setActionBarMenuOnItemClick(new tn5(this, (byte) 23));
        addView(aVar, dve.e(-1, -2, 55));
        mvb mvbVar = new mvb(context, null, null, wqbVar, tm0Var);
        this.a = mvbVar;
        mvbVar.Y0 = true;
        addView(mvbVar, dve.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        c61 c61Var = new c61(wqbVar, context, true);
        this.b = c61Var;
        c61Var.i(nd6.M0(2131751139, null), false, true);
        c61Var.f();
        addView(c61Var, dve.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        tu3 tu3Var = new tu3(context, nd6.M0(2131751140, null));
        this.c = tu3Var;
        tu3Var.setOnClickListener(new ey4(this, context, wqbVar, (byte) 16));
        addView(tu3Var, dve.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        mvbVar.setDelegate(new do4(this));
    }

    public final void a(lq6 lq6Var, mic micVar, wqb wqbVar) {
        int i;
        c61 c61Var = this.b;
        c61Var.a = wqbVar;
        c61Var.F = false;
        c61Var.updateColors();
        int i2 = lq6Var.F;
        if (i2 > 0 && (i = lq6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = micVar;
        long j = lq6Var.d;
        if (j >= 0) {
            this.e = j;
            micVar.p0(j, false);
        } else {
            this.e = micVar.S();
        }
        String path = micVar.G.getPath();
        long U = micVar.U();
        v74 v74Var = micVar.d;
        v74Var.y1();
        this.a.o(false, path, U, v74Var.b0);
        long U2 = micVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, micVar.U())));
        mvb mvbVar = this.a;
        mvbVar.setVideoLeft(max2);
        mvbVar.setVideoRight(max2 + max);
        mvbVar.a1 = 0L;
        mvbVar.b1 = U2;
        hvb hvbVar = mvbVar.h;
        if (hvbVar != null) {
            hvbVar.a(true);
        }
        mvbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(rfc rfcVar) {
        this.n = rfcVar;
    }
}
