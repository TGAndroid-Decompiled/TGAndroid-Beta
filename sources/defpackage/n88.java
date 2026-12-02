package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n88 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final y05 e;
    public final af0 f;
    public final c15 h;
    public TLRPC.Document n;

    public n88(stb stbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        y05 y05Var = new y05(frameLayout, stbVar, false);
        this.e = y05Var;
        frameLayout.setBackground(y05Var);
        addView(frameLayout, tye.e(-1, -1, 119));
        e5f.b(frameLayout, 0.025f, 1.25f);
        af0 af0Var = new af0(context);
        this.f = af0Var;
        frameLayout.addView(af0Var, tye.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            c15 c15Var = new c15(context);
            this.h = c15Var;
            addView(c15Var, tye.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
            return;
        }
        this.h = null;
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        boolean z = true;
        if (i % 3 != 1) {
            z = false;
        }
        if (z) {
            i3 = ol.M(4.0f);
            i2 = ol.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        y05 y05Var = this.e;
        y05Var.d(stargiftattributebackdrop);
        y05Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        af0 af0Var = this.f;
        if (z2) {
            af0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        af0Var.animate().cancel();
        af0Var.setScaleX(f);
        af0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        af0 af0Var = this.f;
        if (document == null) {
            af0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = qe4.x(document.thumbs, ol.M(100.0f), false, null, false);
            af0Var.k(dr5.b(document), "100_100", dr5.c(x, document), "100_100", mr3.f(document, xtb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
