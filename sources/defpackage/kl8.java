package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class kl8 extends FrameLayout {
    public final y0c a;
    public final l61 b;
    public final wv3 c;
    public doc d;
    public long e;
    public float f;
    public ux4 h;
    public glc n;
    public Runnable r;

    public kl8(Context context, iwb iwbVar, bn0 bn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, iwbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(kh6.M0(2131751163, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new rx5(this, (byte) 22));
        addView(aVar, k1f.e(-1, -2, 55));
        y0c y0cVar = new y0c(context, null, null, iwbVar, bn0Var);
        this.a = y0cVar;
        y0cVar.Y0 = true;
        addView(y0cVar, k1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        l61 l61Var = new l61(iwbVar, context, true);
        this.b = l61Var;
        l61Var.i(kh6.M0(2131751164, null), false, true);
        l61Var.f();
        addView(l61Var, k1f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        wv3 wv3Var = new wv3(context, kh6.M0(2131751165, null));
        this.c = wv3Var;
        wv3Var.setOnClickListener(new n15(this, context, iwbVar, (byte) 16));
        addView(wv3Var, k1f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        y0cVar.setDelegate(new kt4(this));
    }

    public final void a(hu6 hu6Var, doc docVar, iwb iwbVar) {
        int i;
        l61 l61Var = this.b;
        l61Var.a = iwbVar;
        l61Var.F = false;
        l61Var.updateColors();
        int i2 = hu6Var.F;
        if (i2 > 0 && (i = hu6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = docVar;
        long j = hu6Var.d;
        if (j >= 0) {
            this.e = j;
            docVar.p0(j, false);
        } else {
            this.e = docVar.S();
        }
        String path = docVar.G.getPath();
        long U = docVar.U();
        b94 b94Var = docVar.d;
        b94Var.y1();
        this.a.o(false, path, U, b94Var.b0);
        long U2 = docVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, docVar.U())));
        y0c y0cVar = this.a;
        y0cVar.setVideoLeft(max2);
        y0cVar.setVideoRight(max2 + max);
        y0cVar.a1 = 0L;
        y0cVar.b1 = U2;
        t0c t0cVar = y0cVar.h;
        if (t0cVar != null) {
            t0cVar.a(true);
        }
        y0cVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(glc glcVar) {
        this.n = glcVar;
    }
}
