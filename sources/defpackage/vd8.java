package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class vd8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final r35 e;
    public final mf0 f;
    public final v35 h;
    public TLRPC.Document n;

    public vd8(k0c k0cVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r35 r35Var = new r35(k0cVar, frameLayout, false);
        this.e = r35Var;
        frameLayout.setBackground(r35Var);
        addView(frameLayout, o6f.e(-1, -1, 119));
        cdf.b(frameLayout, 0.025f, 1.25f);
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        frameLayout.addView(mf0Var, o6f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            v35 v35Var = new v35(context);
            this.h = v35Var;
            addView(v35Var, o6f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = bm.M(4.0f);
            i2 = bm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        r35 r35Var = this.e;
        r35Var.d(stargiftattributebackdrop);
        r35Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        mf0 mf0Var = this.f;
        if (z2) {
            mf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        mf0Var.animate().cancel();
        mf0Var.setScaleX(f);
        mf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        mf0 mf0Var = this.f;
        if (document == null) {
            mf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(gu5.b(document), "100_100", gu5.c(y, document), "100_100", os3.f(document, p0c.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
