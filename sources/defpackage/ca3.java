package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ca3 extends xja {
    public final bm9 i2;
    public final e j2;
    public final ga3 k2;

    public ca3(ga3 ga3Var, e eVar, Context context, int i, boolean z, h8c h8cVar, bm9 bm9Var, e eVar2) {
        super(eVar, context, false, null, i, z, h8cVar, 16);
        this.k2 = ga3Var;
        this.i2 = bm9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        wga wgaVar = this.k2.c;
        bm9 bm9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !bm9Var.E0 && bm9Var.getWindowType() != 13 && !hwc.h(eVar.getCurrentAccount()).p()) {
            try {
                wgaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new d61(wgaVar, null).r(document, cn.W2(xo6.M0(2131743307, null)), xo6.M0(2131746596, null), new mg2(this, (byte) 26)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                rn.g(hwc.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            bm9Var.i(view, obj, false);
            cn.x1(wgaVar);
        }
    }

    @Override
    public final void o() {
        ga3 ga3Var = this.k2;
        if (!ga3Var.w) {
            ga3Var.w = true;
            if (!ga3Var.d) {
                ga3Var.b.updateViewLayout(ga3Var.c, ga3Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof yx1) {
                ((yx1) eVar).la();
            }
            bm9 bm9Var = this.i2;
            if (bm9Var.getDelegate() != null) {
                bm9Var.getDelegate().A();
            }
        }
    }

    @Override
    public final void p(hja hjaVar, pm9 pm9Var) {
        this.i2.i(hjaVar, pm9Var, false);
        cn.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        bm9 bm9Var = this.i2;
        if (bm9Var.getDelegate() != null) {
            return bm9Var.getDelegate().A();
        }
        return false;
    }
}
