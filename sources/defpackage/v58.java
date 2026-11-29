package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v58 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final iz4 e;
    public final df0 f;
    public final mz4 h;
    public TLRPC.Document n;

    public v58(wqb wqbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        iz4 iz4Var = new iz4(frameLayout, wqbVar, false);
        this.e = iz4Var;
        frameLayout.setBackground(iz4Var);
        addView(frameLayout, dve.e(-1, -1, 119));
        s1f.b(frameLayout, 0.025f, 1.25f);
        df0 df0Var = new df0(context);
        this.f = df0Var;
        frameLayout.addView(df0Var, dve.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            mz4 mz4Var = new mz4(context);
            this.h = mz4Var;
            addView(mz4Var, dve.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = hm.L(4.0f);
            i2 = hm.L(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        iz4 iz4Var = this.e;
        iz4Var.d(stargiftattributebackdrop);
        iz4Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        df0 df0Var = this.f;
        if (z2) {
            df0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        df0Var.animate().cancel();
        df0Var.setScaleX(f);
        df0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        df0 df0Var = this.f;
        if (document == null) {
            df0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(100.0f), false, null, false);
            df0Var.k(ep5.b(document), "100_100", ep5.c(w, document), "100_100", sq3.f(document, brb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
