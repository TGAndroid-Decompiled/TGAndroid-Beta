package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class jt8 extends FrameLayout {
    public final acc a;
    public final d81 b;
    public final e04 c;
    public a1d d;
    public long e;
    public float f;
    public o35 h;
    public cxc n;
    public Runnable r;

    public jt8(Context context, z6c z6cVar, so0 so0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, z6cVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(uo6.M0(2131751128, null));
        aVar.M(-1, false);
        aVar.L(587202559, false);
        aVar.setActionBarMenuOnItemClick(new y46(this, (byte) 22));
        addView(aVar, eff.e(-1, -2, 55));
        acc accVar = new acc(context, null, null, z6cVar, so0Var);
        this.a = accVar;
        accVar.b1 = true;
        addView(accVar, eff.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        d81 d81Var = new d81(z6cVar, context, true);
        this.b = d81Var;
        d81Var.i(uo6.M0(2131751129, null), false, true);
        d81Var.f();
        addView(d81Var, eff.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        e04 e04Var = new e04(context, uo6.M0(2131751130, null));
        this.c = e04Var;
        e04Var.setOnClickListener(new o75(this, context, z6cVar, (byte) 16));
        addView(e04Var, eff.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        accVar.setDelegate(new at4(this));
    }

    public final void a(l17 l17Var, a1d a1dVar, z6c z6cVar) {
        int i;
        d81 d81Var = this.b;
        d81Var.a = z6cVar;
        d81Var.I = false;
        d81Var.updateColors();
        int i2 = l17Var.F;
        if (i2 > 0 && (i = l17Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = a1dVar;
        long j = l17Var.d;
        if (j >= 0) {
            this.e = j;
            a1dVar.p0(j, false);
        } else {
            this.e = a1dVar.S();
        }
        String path = a1dVar.J.getPath();
        long U = a1dVar.U();
        yd4 yd4Var = a1dVar.d;
        yd4Var.B1();
        this.a.u(false, path, U, yd4Var.b0);
        long U2 = a1dVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, a1dVar.U())));
        acc accVar = this.a;
        accVar.setVideoLeft(max2);
        accVar.setVideoRight(max2 + max);
        accVar.d1 = 0L;
        accVar.e1 = U2;
        tbc tbcVar = accVar.h;
        if (tbcVar != null) {
            tbcVar.a(true);
        }
        accVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(cxc cxcVar) {
        this.n = cxcVar;
    }
}
