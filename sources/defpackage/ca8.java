package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ca8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final n15 e;
    public final gf0 f;
    public final r15 h;
    public TLRPC.Document n;

    public ca8(nvb nvbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n15 n15Var = new n15(frameLayout, nvbVar, false);
        this.e = n15Var;
        frameLayout.setBackground(n15Var);
        addView(frameLayout, n0f.e(-1, -1, 119));
        b7f.b(frameLayout, 0.025f, 1.25f);
        gf0 gf0Var = new gf0(context);
        this.f = gf0Var;
        frameLayout.addView(gf0Var, n0f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            r15 r15Var = new r15(context);
            this.h = r15Var;
            addView(r15Var, n0f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = ul.M(4.0f);
            i2 = ul.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        n15 n15Var = this.e;
        n15Var.e(stargiftattributebackdrop);
        n15Var.f(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.g(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        gf0 gf0Var = this.f;
        if (z2) {
            gf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        gf0Var.animate().cancel();
        gf0Var.setScaleX(f);
        gf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        gf0 gf0Var = this.f;
        if (document == null) {
            gf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = df4.x(document.thumbs, ul.M(100.0f), false, null, false);
            gf0Var.k(sr5.b(document), "100_100", sr5.c(x, document), "100_100", sr3.f(document, svb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
