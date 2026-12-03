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
    public final z05 e;
    public final bf0 f;
    public final d15 h;
    public TLRPC.Document n;

    public n88(stb stbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        z05 z05Var = new z05(frameLayout, stbVar, false);
        this.e = z05Var;
        frameLayout.setBackground(z05Var);
        addView(frameLayout, sye.e(-1, -1, 119));
        d5f.b(frameLayout, 0.025f, 1.25f);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        frameLayout.addView(bf0Var, sye.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            d15 d15Var = new d15(context);
            this.h = d15Var;
            addView(d15Var, sye.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = pl.M(4.0f);
            i2 = pl.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        z05 z05Var = this.e;
        z05Var.d(stargiftattributebackdrop);
        z05Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        bf0 bf0Var = this.f;
        if (z2) {
            bf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        bf0Var.animate().cancel();
        bf0Var.setScaleX(f);
        bf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        bf0 bf0Var = this.f;
        if (document == null) {
            bf0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = qe4.x(document.thumbs, pl.M(100.0f), false, null, false);
            bf0Var.k(er5.b(document), "100_100", er5.c(x, document), "100_100", nr3.f(document, wtb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
