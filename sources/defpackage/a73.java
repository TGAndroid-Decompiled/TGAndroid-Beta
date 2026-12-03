package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class a73 extends y6a {
    public final s99 f2;
    public final e g2;
    public final e73 h2;

    public a73(e73 e73Var, e eVar, Context context, int i, boolean z, stb stbVar, s99 s99Var, e eVar2) {
        super(eVar, context, false, null, i, z, stbVar, 16);
        this.h2 = e73Var;
        this.f2 = s99Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        fu fuVar = this.h2.c;
        s99 s99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !s99Var.B0 && s99Var.getWindowType() != 13 && !ygc.h(eVar.getCurrentAccount()).p()) {
            try {
                fuVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new c41(fuVar, null).r(document, pl.U2(qf6.M0(2131743499, null)), qf6.M0(2131746749, null), new ce2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                em.g(ygc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            s99Var.i(view, obj, false);
            pl.v1(fuVar);
        }
    }

    @Override
    public final void p() {
        e73 e73Var = this.h2;
        if (!e73Var.w) {
            e73Var.w = true;
            if (!e73Var.d) {
                e73Var.b.updateViewLayout(e73Var.c, e73Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof cw1) {
                ((cw1) eVar).ea();
            }
            s99 s99Var = this.f2;
            if (s99Var.getDelegate() != null) {
                s99Var.getDelegate().m();
            }
        }
    }

    @Override
    public final void q(h6a h6aVar, ga9 ga9Var) {
        this.f2.i(h6aVar, ga9Var, false);
        pl.v1(this.h2.c);
    }

    @Override
    public final boolean t() {
        s99 s99Var = this.f2;
        if (s99Var.getDelegate() != null) {
            return s99Var.getDelegate().m();
        }
        return false;
    }
}
