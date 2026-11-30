package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class lf8 extends FrameLayout {
    public final avb a;
    public final d51 b;
    public final ut3 c;
    public bic d;
    public long e;
    public float f;
    public xu4 h;
    public gfc n;
    public Runnable r;

    public lf8(Context context, kqb kqbVar, tl0 tl0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, kqbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(sc6.M0(2131751162, null));
        aVar.H(-1, false);
        aVar.G(587202559, false);
        aVar.setActionBarMenuOnItemClick(new ym5(this, (byte) 23));
        addView(aVar, que.e(-1, -2, 55));
        avb avbVar = new avb(context, null, null, kqbVar, tl0Var);
        this.a = avbVar;
        avbVar.Y0 = true;
        addView(avbVar, que.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        d51 d51Var = new d51(kqbVar, context, true);
        this.b = d51Var;
        d51Var.i(sc6.M0(2131751163, null), false, true);
        d51Var.f();
        addView(d51Var, que.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        ut3 ut3Var = new ut3(context, sc6.M0(2131751164, null));
        this.c = ut3Var;
        ut3Var.setOnClickListener(new ix4(this, context, kqbVar, (byte) 16));
        addView(ut3Var, que.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        avbVar.setDelegate(new rn4(this));
    }

    public final void a(rp6 rp6Var, bic bicVar, kqb kqbVar) {
        int i;
        d51 d51Var = this.b;
        d51Var.a = kqbVar;
        d51Var.F = false;
        d51Var.updateColors();
        int i2 = rp6Var.F;
        if (i2 > 0 && (i = rp6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = bicVar;
        long j = rp6Var.d;
        if (j >= 0) {
            this.e = j;
            bicVar.p0(j, false);
        } else {
            this.e = bicVar.S();
        }
        String path = bicVar.G.getPath();
        long U = bicVar.U();
        b74 b74Var = bicVar.d;
        b74Var.y1();
        this.a.o(false, path, U, b74Var.b0);
        long U2 = bicVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, bicVar.U())));
        avb avbVar = this.a;
        avbVar.setVideoLeft(max2);
        avbVar.setVideoRight(max2 + max);
        avbVar.a1 = 0L;
        avbVar.b1 = U2;
        vub vubVar = avbVar.h;
        if (vubVar != null) {
            vubVar.a(true);
        }
        avbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(gfc gfcVar) {
        this.n = gfcVar;
    }
}
