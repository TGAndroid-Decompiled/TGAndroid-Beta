package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ul8 extends FrameLayout {
    public final qne a;
    public final v61 b;
    public final zw3 c;
    public ccf d;
    public long e;
    public float f;
    public kz4 h;
    public d8f n;
    public Runnable r;

    public ul8(Context context, wie wieVar, tn0 tn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, wieVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(ki6.M0(2131751128, null));
        aVar.M(-1, false);
        aVar.L(587202559, false);
        aVar.setActionBarMenuOnItemClick(new fz5(this, (byte) 24));
        addView(aVar, nqh.e(-1, -2, 55));
        qne qneVar = new qne(context, null, null, wieVar, tn0Var);
        this.a = qneVar;
        qneVar.b1 = true;
        addView(qneVar, nqh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        v61 v61Var = new v61(wieVar, context, true);
        this.b = v61Var;
        v61Var.i(ki6.M0(2131751129, null), false, true);
        v61Var.f();
        addView(v61Var, nqh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        zw3 zw3Var = new zw3(context, ki6.M0(2131751130, null));
        this.c = zw3Var;
        zw3Var.setOnClickListener(new k35(this, context, wieVar, (byte) 16));
        addView(zw3Var, nqh.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        qneVar.setDelegate(new dy3(this));
    }

    public final void a(uu6 uu6Var, ccf ccfVar, wie wieVar) {
        int i;
        v61 v61Var = this.b;
        v61Var.a = wieVar;
        v61Var.I = false;
        v61Var.updateColors();
        int i2 = uu6Var.F;
        if (i2 > 0 && (i = uu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = ccfVar;
        long j = uu6Var.d;
        if (j >= 0) {
            this.e = j;
            ccfVar.p0(j, false);
        } else {
            this.e = ccfVar.S();
        }
        String path = ccfVar.J.getPath();
        long U = ccfVar.U();
        ea4 ea4Var = ccfVar.d;
        ea4Var.B1();
        this.a.u(false, path, U, ea4Var.b0);
        long U2 = ccfVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, ccfVar.U())));
        qne qneVar = this.a;
        qneVar.setVideoLeft(max2);
        qneVar.setVideoRight(max2 + max);
        qneVar.d1 = 0L;
        qneVar.e1 = U2;
        kne kneVar = qneVar.h;
        if (kneVar != null) {
            kneVar.a(true);
        }
        qneVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(d8f d8fVar) {
        this.n = d8fVar;
    }
}
