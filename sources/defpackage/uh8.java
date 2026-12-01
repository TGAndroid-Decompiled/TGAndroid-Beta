package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class uh8 extends FrameLayout {
    public final kxb a;
    public final o51 b;
    public final su3 c;
    public lkc d;
    public long e;
    public float f;
    public gw4 h;
    public phc n;
    public Runnable r;

    public uh8(Context context, vsb vsbVar, em0 em0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, vsbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(ue6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new dv5(this, (byte) 22));
        addView(aVar, rxe.e(-1, -2, 55));
        kxb kxbVar = new kxb(context, null, null, vsbVar, em0Var);
        this.a = kxbVar;
        kxbVar.Y0 = true;
        addView(kxbVar, rxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o51 o51Var = new o51(vsbVar, context, true);
        this.b = o51Var;
        o51Var.i(ue6.M0(2131751163, null), false, true);
        o51Var.f();
        addView(o51Var, rxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        su3 su3Var = new su3(context, ue6.M0(2131751164, null));
        this.c = su3Var;
        su3Var.setOnClickListener(new zy4(this, context, vsbVar, (byte) 16));
        addView(su3Var, rxe.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        kxbVar.setDelegate(new zo4(this));
    }

    public final void a(rr6 rr6Var, lkc lkcVar, vsb vsbVar) {
        int i;
        o51 o51Var = this.b;
        o51Var.a = vsbVar;
        o51Var.F = false;
        o51Var.updateColors();
        int i2 = rr6Var.F;
        if (i2 > 0 && (i = rr6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = lkcVar;
        long j = rr6Var.d;
        if (j >= 0) {
            this.e = j;
            lkcVar.p0(j, false);
        } else {
            this.e = lkcVar.S();
        }
        String path = lkcVar.G.getPath();
        long U = lkcVar.U();
        y74 y74Var = lkcVar.d;
        y74Var.y1();
        this.a.o(false, path, U, y74Var.b0);
        long U2 = lkcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, lkcVar.U())));
        kxb kxbVar = this.a;
        kxbVar.setVideoLeft(max2);
        kxbVar.setVideoRight(max2 + max);
        kxbVar.a1 = 0L;
        kxbVar.b1 = U2;
        fxb fxbVar = kxbVar.h;
        if (fxbVar != null) {
            fxbVar.a(true);
        }
        kxbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(phc phcVar) {
        this.n = phcVar;
    }
}
