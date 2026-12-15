package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class v73 extends maa {
    public final jd9 f2;
    public final e g2;
    public final z73 h2;

    public v73(z73 z73Var, e eVar, Context context, int i, boolean z, yxb yxbVar, jd9 jd9Var, e eVar2) {
        super(eVar, context, false, null, i, z, yxbVar, 16);
        this.h2 = z73Var;
        this.f2 = jd9Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        m7a m7aVar = this.h2.c;
        jd9 jd9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !jd9Var.B0 && jd9Var.getWindowType() != 13 && !dlc.h(eVar.getCurrentAccount()).p()) {
            try {
                m7aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(m7aVar, null).r(document, bm.V2(hi6.M0(2131743419, null)), hi6.M0(2131746677, null), new pe2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                qm.g(dlc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            jd9Var.i(view, obj, false);
            bm.w1(m7aVar);
        }
    }

    @Override
    public final void p() {
        z73 z73Var = this.h2;
        if (!z73Var.w) {
            z73Var.w = true;
            if (!z73Var.d) {
                z73Var.b.updateViewLayout(z73Var.c, z73Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof gw1) {
                ((gw1) eVar).ba();
            }
            jd9 jd9Var = this.f2;
            if (jd9Var.getDelegate() != null) {
                jd9Var.getDelegate().o();
            }
        }
    }

    @Override
    public final void q(u9a u9aVar, xd9 xd9Var) {
        this.f2.i(u9aVar, xd9Var, false);
        bm.w1(this.h2.c);
    }

    @Override
    public final boolean t() {
        jd9 jd9Var = this.f2;
        if (jd9Var.getDelegate() != null) {
            return jd9Var.getDelegate().o();
        }
        return false;
    }
}
