package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v98 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final h15 e;
    public final bf0 f;
    public final l15 h;
    public TLRPC.Document n;

    public v98(hvb hvbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        h15 h15Var = new h15(frameLayout, hvbVar, false);
        this.e = h15Var;
        frameLayout.setBackground(h15Var);
        addView(frameLayout, j0f.e(-1, -1, 119));
        x6f.b(frameLayout, 0.025f, 1.25f);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        frameLayout.addView(bf0Var, j0f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            l15 l15Var = new l15(context);
            this.h = l15Var;
            addView(l15Var, j0f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
        this.b = (TL_stars.starGiftAttributeBackdrop) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        h15 h15Var = this.e;
        h15Var.d(stargiftattributebackdrop);
        h15Var.e(this.c);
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
            TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(100.0f), false, null, false);
            bf0Var.k(lr5.b(document), "100_100", lr5.c(x, document), "100_100", nr3.f(document, lvb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
