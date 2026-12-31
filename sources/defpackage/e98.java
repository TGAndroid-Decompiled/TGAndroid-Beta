package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class e98 extends FrameLayout {
    public long a;
    public twc b;
    public zwc c;
    public final FrameLayout d;
    public final u15 e;
    public final wf0 f;
    public final y15 h;
    public TLRPC.Document n;

    public e98(wue wueVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        u15 u15Var = new u15(wueVar, frameLayout, false);
        this.e = u15Var;
        frameLayout.setBackground(u15Var);
        addView(frameLayout, g2i.e(-1, -1, 119));
        u8i.b(frameLayout, 0.025f, 1.25f);
        wf0 wf0Var = new wf0(context);
        this.f = wf0Var;
        frameLayout.addView(wf0Var, g2i.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (z) {
            y15 y15Var = new y15(context);
            this.h = y15Var;
            addView(y15Var, g2i.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
            return;
        }
        this.h = null;
    }

    public final void a(int i, nxc nxcVar) {
        int i2;
        int i3;
        this.a = nxcVar.id;
        boolean z = true;
        if (i % 3 != 1) {
            z = false;
        }
        if (z) {
            i3 = pm.M(4.0f);
            i2 = pm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(roe.b(nxcVar), nxcVar);
        this.b = (twc) l0b.i(nxcVar.attributes, twc.class);
        this.c = (zwc) l0b.i(nxcVar.attributes, zwc.class);
        twc twcVar = this.b;
        u15 u15Var = this.e;
        u15Var.d(twcVar);
        u15Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        this.e.f(z, z2);
        if (z) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        wf0 wf0Var = this.f;
        if (z2) {
            wf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        wf0Var.animate().cancel();
        wf0Var.setScaleX(f);
        wf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, fwc fwcVar) {
        wf0 wf0Var = this.f;
        if (document == null) {
            wf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(100.0f), false, null, false);
            wf0Var.k(tq5.c(document), "100_100", tq5.d(y, document), "100_100", lr3.f(document, ave.U6, 0.3f, null), fwcVar);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
