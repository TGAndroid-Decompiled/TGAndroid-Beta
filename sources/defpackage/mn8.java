package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class mn8 extends FrameLayout {
    public final rqe a;
    public final w61 b;
    public final ax3 c;
    public yff d;
    public long e;
    public float f;
    public lz4 h;
    public ubf n;
    public Runnable r;

    public mn8(Context context, ule uleVar, tn0 tn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, uleVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(fj6.M0(2131751128, null));
        aVar.M(-1, false);
        aVar.L(587202559, false);
        aVar.setActionBarMenuOnItemClick(new gz5(this, (byte) 25));
        addView(aVar, euh.e(-1, -2, 55));
        rqe rqeVar = new rqe(context, null, null, uleVar, tn0Var);
        this.a = rqeVar;
        rqeVar.b1 = true;
        addView(rqeVar, euh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        w61 w61Var = new w61(uleVar, context, true);
        this.b = w61Var;
        w61Var.i(fj6.M0(2131751129, null), false, true);
        w61Var.f();
        addView(w61Var, euh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        ax3 ax3Var = new ax3(context, fj6.M0(2131751130, null));
        this.c = ax3Var;
        ax3Var.setOnClickListener(new l35(this, context, uleVar, (byte) 16));
        addView(ax3Var, euh.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        rqeVar.setDelegate(new ey3(this));
    }

    public final void a(bw6 bw6Var, yff yffVar, ule uleVar) {
        int i;
        w61 w61Var = this.b;
        w61Var.a = uleVar;
        w61Var.I = false;
        w61Var.updateColors();
        int i2 = bw6Var.F;
        if (i2 > 0 && (i = bw6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = yffVar;
        long j = bw6Var.d;
        if (j >= 0) {
            this.e = j;
            yffVar.p0(j, false);
        } else {
            this.e = yffVar.S();
        }
        String path = yffVar.J.getPath();
        long U = yffVar.U();
        fa4 fa4Var = yffVar.d;
        fa4Var.B1();
        this.a.u(false, path, U, fa4Var.b0);
        long U2 = yffVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, yffVar.U())));
        rqe rqeVar = this.a;
        rqeVar.setVideoLeft(max2);
        rqeVar.setVideoRight(max2 + max);
        rqeVar.d1 = 0L;
        rqeVar.e1 = U2;
        lqe lqeVar = rqeVar.h;
        if (lqeVar != null) {
            lqeVar.a(true);
        }
        rqeVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(ubf ubfVar) {
        this.n = ubfVar;
    }
}
