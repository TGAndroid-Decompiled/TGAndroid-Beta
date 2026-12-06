package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class d73 extends r8a {
    public final ib9 f2;
    public final e g2;
    public final h73 h2;

    public d73(h73 h73Var, e eVar, Context context, int i, boolean z, nvb nvbVar, ib9 ib9Var, e eVar2) {
        super(eVar, context, false, null, i, z, nvbVar, 16);
        this.h2 = h73Var;
        this.f2 = ib9Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        ku kuVar = this.h2.c;
        ib9 ib9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !ib9Var.B0 && ib9Var.getWindowType() != 13 && !uic.h(eVar.getCurrentAccount()).p()) {
            try {
                kuVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new h41(kuVar, null).r(document, ul.U2(fg6.M0(2131743458, null)), fg6.M0(2131746710, null), new ge2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                jm.g(uic.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            ib9Var.i(view, obj, false);
            ul.v1(kuVar);
        }
    }

    @Override
    public final void p() {
        h73 h73Var = this.h2;
        if (!h73Var.w) {
            h73Var.w = true;
            if (!h73Var.d) {
                h73Var.b.updateViewLayout(h73Var.c, h73Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof gw1) {
                ((gw1) eVar).ea();
            }
            ib9 ib9Var = this.f2;
            if (ib9Var.getDelegate() != null) {
                ib9Var.getDelegate().s();
            }
        }
    }

    @Override
    public final void q(a8a a8aVar, wb9 wb9Var) {
        this.f2.i(a8aVar, wb9Var, false);
        ul.v1(this.h2.c);
    }

    @Override
    public final boolean t() {
        ib9 ib9Var = this.f2;
        if (ib9Var.getDelegate() != null) {
            return ib9Var.getDelegate().s();
        }
        return false;
    }
}
