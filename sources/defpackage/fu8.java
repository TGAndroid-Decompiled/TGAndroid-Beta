package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class fu8 extends FrameLayout {
    public final owd a;
    public final z71 b;
    public final a04 c;
    public rle d;
    public long e;
    public float f;
    public l35 h;
    public qhe n;
    public Runnable r;

    public fu8(Context context, krd krdVar, po0 po0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, krdVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(qo6.M0(2131751128, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new t46(this, (byte) 23));
        addView(aVar, tzg.e(-1, -2, 55));
        owd owdVar = new owd(context, null, null, krdVar, po0Var);
        this.a = owdVar;
        owdVar.b1 = true;
        addView(owdVar, tzg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        z71 z71Var = new z71(krdVar, context, true);
        this.b = z71Var;
        z71Var.i(qo6.M0(2131751129, null), false, true);
        z71Var.f();
        addView(z71Var, tzg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        a04 a04Var = new a04(context, qo6.M0(2131751130, null));
        this.c = a04Var;
        a04Var.setOnClickListener(new l75(this, context, krdVar, (byte) 16));
        addView(a04Var, tzg.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        owdVar.setDelegate(new us4(this));
    }

    public final void a(t17 t17Var, rle rleVar, krd krdVar) {
        int i;
        z71 z71Var = this.b;
        z71Var.a = krdVar;
        z71Var.I = false;
        z71Var.updateColors();
        int i2 = t17Var.F;
        if (i2 > 0 && (i = t17Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = rleVar;
        long j = t17Var.d;
        if (j >= 0) {
            this.e = j;
            rleVar.p0(j, false);
        } else {
            this.e = rleVar.S();
        }
        String path = rleVar.J.getPath();
        long U = rleVar.U();
        td4 td4Var = rleVar.d;
        td4Var.B1();
        this.a.u(false, path, U, td4Var.b0);
        long U2 = rleVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, rleVar.U())));
        owd owdVar = this.a;
        owdVar.setVideoLeft(max2);
        owdVar.setVideoRight(max2 + max);
        owdVar.d1 = 0L;
        owdVar.e1 = U2;
        iwd iwdVar = owdVar.h;
        if (iwdVar != null) {
            iwdVar.a(true);
        }
        owdVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(qhe qheVar) {
        this.n = qheVar;
    }
}
