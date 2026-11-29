package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class h63 extends g4a {
    public final x69 f2;
    public final e g2;
    public final l63 h2;

    public h63(l63 l63Var, e eVar, Context context, int i, boolean z, wqb wqbVar, x69 x69Var, e eVar2) {
        super(eVar, context, false, null, i, z, wqbVar, 16);
        this.h2 = l63Var;
        this.f2 = x69Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        su suVar = this.h2.c;
        x69 x69Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !x69Var.B0 && x69Var.getWindowType() != 13 && !aec.h(eVar.getCurrentAccount()).p()) {
            try {
                suVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new d41(suVar, null).r(document, hm.S2(nd6.M0(2131743484, null)), nd6.M0(2131746730, null), new rd2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                wm.g(aec.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            x69Var.i(view, obj, false);
            hm.t1(suVar);
        }
    }

    @Override
    public final void p() {
        l63 l63Var = this.h2;
        if (!l63Var.w) {
            l63Var.w = true;
            if (!l63Var.d) {
                l63Var.b.updateViewLayout(l63Var.c, l63Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof zv1) {
                ((zv1) eVar).fa();
            }
            x69 x69Var = this.f2;
            if (x69Var.getDelegate() != null) {
                x69Var.getDelegate().c();
            }
        }
    }

    @Override
    public final void q(p3a p3aVar, l79 l79Var) {
        this.f2.i(p3aVar, l79Var, false);
        hm.t1(this.h2.c);
    }

    @Override
    public final boolean t() {
        x69 x69Var = this.f2;
        if (x69Var.getDelegate() != null) {
            return x69Var.getDelegate().c();
        }
        return false;
    }
}
