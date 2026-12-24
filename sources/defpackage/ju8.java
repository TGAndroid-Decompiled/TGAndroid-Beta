package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ju8 extends FrameLayout {
    public final kdc a;
    public final f81 b;
    public final g04 c;
    public m2d d;
    public long e;
    public float f;
    public q35 h;
    public kyc n;
    public Runnable r;

    public ju8(Context context, h8c h8cVar, to0 to0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, h8cVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(xo6.M0(2131751128, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new b56(this, (byte) 23));
        addView(aVar, mgf.e(-1, -2, 55));
        kdc kdcVar = new kdc(context, null, null, h8cVar, to0Var);
        this.a = kdcVar;
        kdcVar.b1 = true;
        addView(kdcVar, mgf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        f81 f81Var = new f81(h8cVar, context, true);
        this.b = f81Var;
        f81Var.i(xo6.M0(2131751129, null), false, true);
        f81Var.f();
        addView(f81Var, mgf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        g04 g04Var = new g04(context, xo6.M0(2131751130, null));
        this.c = g04Var;
        g04Var.setOnClickListener(new r75(this, context, h8cVar, (byte) 16));
        addView(g04Var, mgf.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        kdcVar.setDelegate(new ct4(this));
    }

    public final void a(a27 a27Var, m2d m2dVar, h8c h8cVar) {
        int i;
        f81 f81Var = this.b;
        f81Var.a = h8cVar;
        f81Var.I = false;
        f81Var.updateColors();
        int i2 = a27Var.F;
        if (i2 > 0 && (i = a27Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = m2dVar;
        long j = a27Var.d;
        if (j >= 0) {
            this.e = j;
            m2dVar.p0(j, false);
        } else {
            this.e = m2dVar.S();
        }
        String path = m2dVar.J.getPath();
        long U = m2dVar.U();
        ae4 ae4Var = m2dVar.d;
        ae4Var.B1();
        this.a.u(false, path, U, ae4Var.b0);
        long U2 = m2dVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, m2dVar.U())));
        kdc kdcVar = this.a;
        kdcVar.setVideoLeft(max2);
        kdcVar.setVideoRight(max2 + max);
        kdcVar.d1 = 0L;
        kdcVar.e1 = U2;
        edc edcVar = kdcVar.h;
        if (edcVar != null) {
            edcVar.a(true);
        }
        kdcVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(kyc kycVar) {
        this.n = kycVar;
    }
}
