package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class oi8 extends FrameLayout {
    public final iyb a;
    public final a61 b;
    public final mv3 c;
    public mlc d;
    public long e;
    public float f;
    public bx4 h;
    public qic n;
    public Runnable r;

    public oi8(Context context, stb stbVar, qm0 qm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, stbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(pf6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new yv5(this, (byte) 22));
        addView(aVar, tye.e(-1, -2, 55));
        iyb iybVar = new iyb(context, null, null, stbVar, qm0Var);
        this.a = iybVar;
        iybVar.Y0 = true;
        addView(iybVar, tye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        a61 a61Var = new a61(stbVar, context, true);
        this.b = a61Var;
        a61Var.i(pf6.M0(2131751163, null), false, true);
        a61Var.f();
        addView(a61Var, tye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        mv3 mv3Var = new mv3(context, pf6.M0(2131751164, null));
        this.c = mv3Var;
        mv3Var.setOnClickListener(new uz4(this, context, stbVar, (byte) 16));
        addView(mv3Var, tye.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        iybVar.setDelegate(new tp4(this));
    }

    public final void a(ls6 ls6Var, mlc mlcVar, stb stbVar) {
        int i;
        a61 a61Var = this.b;
        a61Var.a = stbVar;
        a61Var.F = false;
        a61Var.updateColors();
        int i2 = ls6Var.F;
        if (i2 > 0 && (i = ls6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = mlcVar;
        long j = ls6Var.d;
        if (j >= 0) {
            this.e = j;
            mlcVar.p0(j, false);
        } else {
            this.e = mlcVar.S();
        }
        String path = mlcVar.G.getPath();
        long U = mlcVar.U();
        t84 t84Var = mlcVar.d;
        t84Var.y1();
        this.a.o(false, path, U, t84Var.b0);
        long U2 = mlcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, mlcVar.U())));
        iyb iybVar = this.a;
        iybVar.setVideoLeft(max2);
        iybVar.setVideoRight(max2 + max);
        iybVar.a1 = 0L;
        iybVar.b1 = U2;
        cyb cybVar = iybVar.h;
        if (cybVar != null) {
            cybVar.a(true);
        }
        iybVar.k();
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
