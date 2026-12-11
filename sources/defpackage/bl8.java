package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class bl8 extends FrameLayout {
    public final t0c a;
    public final l61 b;
    public final uv3 c;
    public tnc d;
    public long e;
    public float f;
    public sx4 h;
    public xkc n;
    public Runnable r;

    public bl8(Context context, ewb ewbVar, cn0 cn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, ewbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(jh6.M0(2131751164, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new px5(this, (byte) 22));
        addView(aVar, b1f.e(-1, -2, 55));
        t0c t0cVar = new t0c(context, null, null, ewbVar, cn0Var);
        this.a = t0cVar;
        t0cVar.Y0 = true;
        addView(t0cVar, b1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        l61 l61Var = new l61(ewbVar, context, true);
        this.b = l61Var;
        l61Var.i(jh6.M0(2131751165, null), false, true);
        l61Var.f();
        addView(l61Var, b1f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        uv3 uv3Var = new uv3(context, jh6.M0(2131751166, null));
        this.c = uv3Var;
        uv3Var.setOnClickListener(new n15(this, context, ewbVar, (byte) 16));
        addView(uv3Var, b1f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        t0cVar.setDelegate(new it4(this));
    }

    public final void a(vt6 vt6Var, tnc tncVar, ewb ewbVar) {
        int i;
        l61 l61Var = this.b;
        l61Var.a = ewbVar;
        l61Var.F = false;
        l61Var.updateColors();
        int i2 = vt6Var.F;
        if (i2 > 0 && (i = vt6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = tncVar;
        long j = vt6Var.d;
        if (j >= 0) {
            this.e = j;
            tncVar.p0(j, false);
        } else {
            this.e = tncVar.S();
        }
        String path = tncVar.G.getPath();
        long U = tncVar.U();
        a94 a94Var = tncVar.d;
        a94Var.y1();
        this.a.o(false, path, U, a94Var.b0);
        long U2 = tncVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, tncVar.U())));
        t0c t0cVar = this.a;
        t0cVar.setVideoLeft(max2);
        t0cVar.setVideoRight(max2 + max);
        t0cVar.a1 = 0L;
        t0cVar.b1 = U2;
        o0c o0cVar = t0cVar.h;
        if (o0cVar != null) {
            o0cVar.a(true);
        }
        t0cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(xkc xkcVar) {
        this.n = xkcVar;
    }
}
