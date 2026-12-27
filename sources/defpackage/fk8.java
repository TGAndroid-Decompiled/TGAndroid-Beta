package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fk8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final o85 e;
    public final vg0 f;
    public final s85 h;
    public TLRPC.Document n;

    public fk8(krd krdVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        o85 o85Var = new o85(krdVar, frameLayout, false);
        this.e = o85Var;
        frameLayout.setBackground(o85Var);
        addView(frameLayout, tzg.e(-1, -1, 119));
        m6h.b(frameLayout, 0.025f, 1.25f);
        vg0 vg0Var = new vg0(context);
        this.f = vg0Var;
        frameLayout.addView(vg0Var, tzg.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            s85 s85Var = new s85(context);
            this.h = s85Var;
            addView(s85Var, tzg.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = an.M(4.0f);
            i2 = an.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        o85 o85Var = this.e;
        o85Var.d(stargiftattributebackdrop);
        o85Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        vg0 vg0Var = this.f;
        if (z2) {
            vg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        vg0Var.animate().cancel();
        vg0Var.setScaleX(f);
        vg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        vg0 vg0Var = this.f;
        if (document == null) {
            vg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(100.0f), false, null, false);
            vg0Var.k(oz5.b(document), "100_100", oz5.c(y, document), "100_100", bw3.f(document, ord.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
