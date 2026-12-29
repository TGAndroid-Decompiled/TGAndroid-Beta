package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class td8 extends FrameLayout {
    public long a;
    public jsc b;
    public psc c;
    public final FrameLayout d;
    public final n45 e;
    public final cg0 f;
    public final r45 h;
    public TLRPC.Document n;

    public td8(ule uleVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n45 n45Var = new n45(uleVar, frameLayout, false);
        this.e = n45Var;
        frameLayout.setBackground(n45Var);
        addView(frameLayout, euh.e(-1, -1, 119));
        u0i.b(frameLayout, 0.025f, 1.25f);
        cg0 cg0Var = new cg0(context);
        this.f = cg0Var;
        frameLayout.addView(cg0Var, euh.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            r45 r45Var = new r45(context);
            this.h = r45Var;
            addView(r45Var, euh.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
            i3 = nm.M(4.0f);
            i2 = nm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
        this.c = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
        jsc jscVar = this.b;
        n45 n45Var = this.e;
        n45Var.d(jscVar);
        n45Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        cg0 cg0Var = this.f;
        if (z2) {
            cg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        cg0Var.animate().cancel();
        cg0Var.setScaleX(f);
        cg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        cg0 cg0Var = this.f;
        if (document == null) {
            cg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(100.0f), false, null, false);
            cg0Var.k(au5.b(document), "100_100", au5.c(y, document), "100_100", bt3.f(document, yle.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
