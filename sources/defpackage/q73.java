package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class q73 extends jca {
    public final hf9 f2;
    public final e g2;
    public final u73 h2;

    public q73(u73 u73Var, e eVar, Context context, int i, boolean z, k0c k0cVar, hf9 hf9Var, e eVar2) {
        super(eVar, context, false, null, i, z, k0cVar, 16);
        this.h2 = u73Var;
        this.f2 = hf9Var;
        this.g2 = eVar2;
    }

    @Override
    public final void k() {
        this.h2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        k9a k9aVar = this.h2.c;
        hf9 hf9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !hf9Var.B0 && hf9Var.getWindowType() != 13 && !znc.h(eVar.getCurrentAccount()).p()) {
            try {
                k9aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new j41(k9aVar, null).r(document, bm.W2(wi6.M0(2131743338, null)), wi6.M0(2131746627, null), new pe2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                qm.g(znc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            hf9Var.i(view, obj, false);
            bm.x1(k9aVar);
        }
    }

    @Override
    public final void o() {
        u73 u73Var = this.h2;
        if (!u73Var.w) {
            u73Var.w = true;
            if (!u73Var.d) {
                u73Var.b.updateViewLayout(u73Var.c, u73Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof zv1) {
                ((zv1) eVar).da();
            }
            hf9 hf9Var = this.f2;
            if (hf9Var.getDelegate() != null) {
                hf9Var.getDelegate().p();
            }
        }
    }

    @Override
    public final void p(sba sbaVar, vf9 vf9Var) {
        this.f2.i(sbaVar, vf9Var, false);
        bm.x1(this.h2.c);
    }

    @Override
    public final boolean s() {
        hf9 hf9Var = this.f2;
        if (hf9Var.getDelegate() != null) {
            return hf9Var.getDelegate().p();
        }
        return false;
    }
}
