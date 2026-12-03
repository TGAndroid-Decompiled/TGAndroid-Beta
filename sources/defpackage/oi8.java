package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class oi8 extends FrameLayout {
    public final hyb a;
    public final b61 b;
    public final nv3 c;
    public mlc d;
    public long e;
    public float f;
    public cx4 h;
    public qic n;
    public Runnable r;

    public oi8(Context context, stb stbVar, rm0 rm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, stbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(qf6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new zv5(this, (byte) 22));
        addView(aVar, sye.e(-1, -2, 55));
        hyb hybVar = new hyb(context, null, null, stbVar, rm0Var);
        this.a = hybVar;
        hybVar.Y0 = true;
        addView(hybVar, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        b61 b61Var = new b61(stbVar, context, true);
        this.b = b61Var;
        b61Var.i(qf6.M0(2131751163, null), false, true);
        b61Var.f();
        addView(b61Var, sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        nv3 nv3Var = new nv3(context, qf6.M0(2131751164, null));
        this.c = nv3Var;
        nv3Var.setOnClickListener(new vz4(this, context, stbVar, (byte) 16));
        addView(nv3Var, sye.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        hybVar.setDelegate(new up4(this));
    }

    public final void a(ms6 ms6Var, mlc mlcVar, stb stbVar) {
        int i;
        b61 b61Var = this.b;
        b61Var.a = stbVar;
        b61Var.F = false;
        b61Var.updateColors();
        int i2 = ms6Var.F;
        if (i2 > 0 && (i = ms6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = mlcVar;
        long j = ms6Var.d;
        if (j >= 0) {
            this.e = j;
            mlcVar.p0(j, false);
        } else {
            this.e = mlcVar.S();
        }
        String path = mlcVar.G.getPath();
        long U = mlcVar.U();
        u84 u84Var = mlcVar.d;
        u84Var.y1();
        this.a.o(false, path, U, u84Var.b0);
        long U2 = mlcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, mlcVar.U())));
        hyb hybVar = this.a;
        hybVar.setVideoLeft(max2);
        hybVar.setVideoRight(max2 + max);
        hybVar.a1 = 0L;
        hybVar.b1 = U2;
        cyb cybVar = hybVar.h;
        if (cybVar != null) {
            cybVar.a(true);
        }
        hybVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(qic qicVar) {
        this.n = qicVar;
    }
}
