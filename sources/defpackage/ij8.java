package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ij8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final r85 e;
    public final yg0 f;
    public final v85 h;
    public TLRPC.Document n;

    public ij8(z6c z6cVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r85 r85Var = new r85(z6cVar, frameLayout, false);
        this.e = r85Var;
        frameLayout.setBackground(r85Var);
        addView(frameLayout, eff.e(-1, -1, 119));
        slf.b(frameLayout, 0.025f, 1.25f);
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        frameLayout.addView(yg0Var, eff.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            v85 v85Var = new v85(context);
            this.h = v85Var;
            addView(v85Var, eff.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = cn.M(4.0f);
            i2 = cn.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        r85 r85Var = this.e;
        r85Var.d(stargiftattributebackdrop);
        r85Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        yg0 yg0Var = this.f;
        if (z2) {
            yg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        yg0Var.animate().cancel();
        yg0Var.setScaleX(f);
        yg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        yg0 yg0Var = this.f;
        if (document == null) {
            yg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(100.0f), false, null, false);
            yg0Var.k(tz5.b(document), "100_100", tz5.c(y, document), "100_100", fw3.f(document, d7c.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
