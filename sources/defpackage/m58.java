package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m58 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final my4 e;
    public final de0 f;
    public final qy4 h;
    public TLRPC.Document n;

    public m58(kqb kqbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        my4 my4Var = new my4(frameLayout, kqbVar, false);
        this.e = my4Var;
        frameLayout.setBackground(my4Var);
        addView(frameLayout, que.e(-1, -1, 119));
        g1f.b(frameLayout, 0.025f, 1.25f);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        frameLayout.addView(de0Var, que.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            qy4 qy4Var = new qy4(context);
            this.h = qy4Var;
            addView(qy4Var, que.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = gl.M(4.0f);
            i2 = gl.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        my4 my4Var = this.e;
        my4Var.d(stargiftattributebackdrop);
        my4Var.e(this.c);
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
            TLRPC.PhotoSize x = tc4.x(document.thumbs, gl.M(100.0f), false, null, false);
            de0Var.k(io5.b(document), "100_100", io5.c(x, document), "100_100", vp3.f(document, pqb.a7, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
