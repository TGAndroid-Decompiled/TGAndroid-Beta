package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ni8 extends FrameLayout {
    public final hyb a;
    public final a61 b;
    public final mv3 c;
    public llc d;
    public long e;
    public float f;
    public ax4 h;
    public pic n;
    public Runnable r;

    public ni8(Context context, rtb rtbVar, qm0 qm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, rtbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(of6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new xv5(this, (byte) 22));
        addView(aVar, sye.e(-1, -2, 55));
        hyb hybVar = new hyb(context, null, null, rtbVar, qm0Var);
        this.a = hybVar;
        hybVar.Y0 = true;
        addView(hybVar, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        a61 a61Var = new a61(rtbVar, context, true);
        this.b = a61Var;
        a61Var.i(of6.M0(2131751163, null), false, true);
        a61Var.f();
        addView(a61Var, sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        mv3 mv3Var = new mv3(context, of6.M0(2131751164, null));
        this.c = mv3Var;
        mv3Var.setOnClickListener(new tz4(this, context, rtbVar, (byte) 16));
        addView(mv3Var, sye.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        hybVar.setDelegate(new sp4(this));
    }

    public final void a(ks6 ks6Var, llc llcVar, rtb rtbVar) {
        int i;
        a61 a61Var = this.b;
        a61Var.a = rtbVar;
        a61Var.F = false;
        a61Var.updateColors();
        int i2 = ks6Var.F;
        if (i2 > 0 && (i = ks6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = llcVar;
        long j = ks6Var.d;
        if (j >= 0) {
            this.e = j;
            llcVar.p0(j, false);
        } else {
            this.e = llcVar.S();
        }
        String path = llcVar.G.getPath();
        long U = llcVar.U();
        t84 t84Var = llcVar.d;
        t84Var.y1();
        this.a.o(false, path, U, t84Var.b0);
        long U2 = llcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, llcVar.U())));
        hyb hybVar = this.a;
        hybVar.setVideoLeft(max2);
        hybVar.setVideoRight(max2 + max);
        hybVar.a1 = 0L;
        hybVar.b1 = U2;
        byb bybVar = hybVar.h;
        if (bybVar != null) {
            bybVar.a(true);
        }
        hybVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(pic picVar) {
        this.n = picVar;
    }
}
