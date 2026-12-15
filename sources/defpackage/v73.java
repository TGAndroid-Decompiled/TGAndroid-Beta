package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class v73 extends naa {
    public final kd9 f2;
    public final e g2;
    public final z73 h2;

    public v73(z73 z73Var, e eVar, Context context, int i, boolean z, ayb aybVar, kd9 kd9Var, e eVar2) {
        super(eVar, context, false, null, i, z, aybVar, 16);
        this.h2 = z73Var;
        this.f2 = kd9Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        n7a n7aVar = this.h2.c;
        kd9 kd9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !kd9Var.B0 && kd9Var.getWindowType() != 13 && !glc.h(eVar.getCurrentAccount()).p()) {
            try {
                n7aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(n7aVar, null).r(document, bm.V2(ii6.M0(2131743419, null)), ii6.M0(2131746677, null), new pe2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                qm.g(glc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            kd9Var.i(view, obj, false);
            bm.w1(n7aVar);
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
            kd9 kd9Var = this.f2;
            if (kd9Var.getDelegate() != null) {
                kd9Var.getDelegate().o();
            }
        }
    }

    @Override
    public final void q(v9a v9aVar, yd9 yd9Var) {
        this.f2.i(v9aVar, yd9Var, false);
        bm.w1(this.h2.c);
    }

    @Override
    public final boolean t() {
        kd9 kd9Var = this.f2;
        if (kd9Var.getDelegate() != null) {
            return kd9Var.getDelegate().o();
        }
        return false;
    }
}
