package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class t68 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final hz4 e;
    public final de0 f;
    public final lz4 h;
    public TLRPC.Document n;

    public t68(trb trbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        hz4 hz4Var = new hz4(frameLayout, trbVar, false);
        this.e = hz4Var;
        frameLayout.setBackground(hz4Var);
        addView(frameLayout, rwe.e(-1, -1, 119));
        c3f.b(frameLayout, 0.025f, 1.25f);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        frameLayout.addView(de0Var, rwe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            lz4 lz4Var = new lz4(context);
            this.h = lz4Var;
            addView(lz4Var, rwe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = hl.M(4.0f);
            i2 = hl.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        hz4 hz4Var = this.e;
        hz4Var.d(stargiftattributebackdrop);
        hz4Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        de0 de0Var = this.f;
        if (z2) {
            de0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        de0Var.animate().cancel();
        de0Var.setScaleX(f);
        de0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        de0 de0Var = this.f;
        if (document == null) {
            de0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(100.0f), false, null, false);
            de0Var.k(mp5.b(document), "100_100", mp5.c(x, document), "100_100", yp3.f(document, xrb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
