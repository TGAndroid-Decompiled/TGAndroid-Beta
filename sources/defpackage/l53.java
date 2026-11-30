package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class l53 extends f5a {
    public final w79 f2;
    public final e g2;
    public final p53 h2;

    public l53(p53 p53Var, e eVar, Context context, int i, boolean z, trb trbVar, w79 w79Var, e eVar2) {
        super(eVar, context, false, null, i, z, trbVar, 16);
        this.h2 = p53Var;
        this.f2 = w79Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        st stVar = this.h2.c;
        w79 w79Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !w79Var.B0 && w79Var.getWindowType() != 13 && !wec.h(eVar.getCurrentAccount()).p()) {
            try {
                stVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new e31(stVar, null).r(document, hl.T2(xd6.M0(2131743508, null)), xd6.M0(2131746754, null), new fe2(this, (byte) 23)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                wl.g(wec.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            w79Var.i(view, obj, false);
            hl.u1(stVar);
        }
    }

    @Override
    public final void p() {
        p53 p53Var = this.h2;
        if (!p53Var.w) {
            p53Var.w = true;
            if (!p53Var.d) {
                p53Var.b.updateViewLayout(p53Var.c, p53Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof cv1) {
                ((cv1) eVar).da();
            }
            w79 w79Var = this.f2;
            if (w79Var.getDelegate() != null) {
                w79Var.getDelegate().c();
            }
        }
    }

    @Override
    public final void q(o4a o4aVar, k89 k89Var) {
        this.f2.i(o4aVar, k89Var, false);
        hl.u1(this.h2.c);
    }

    @Override
    public final boolean t() {
        w79 w79Var = this.f2;
        if (w79Var.getDelegate() != null) {
            return w79Var.getDelegate().c();
        }
        return false;
    }
}
