package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class t93 extends pja {
    public final vl9 i2;
    public final e j2;
    public final x93 k2;

    public t93(x93 x93Var, e eVar, Context context, int i, boolean z, krd krdVar, vl9 vl9Var, e eVar2) {
        super(eVar, context, false, null, i, z, krdVar, 16);
        this.k2 = x93Var;
        this.i2 = vl9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        pga pgaVar = this.k2.c;
        vl9 vl9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !vl9Var.E0 && vl9Var.getWindowType() != 13 && !mfe.h(eVar.getCurrentAccount()).p()) {
            try {
                pgaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new x51(pgaVar, null).r(document, an.X2(qo6.M0(2131743310, null)), qo6.M0(2131746599, null), new xc2(this, (byte) 27)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                pn.g(mfe.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            vl9Var.i(view, obj, false);
            an.x1(pgaVar);
        }
    }

    @Override
    public final void o() {
        x93 x93Var = this.k2;
        if (!x93Var.w) {
            x93Var.w = true;
            if (!x93Var.d) {
                x93Var.b.updateViewLayout(x93Var.c, x93Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof rx1) {
                ((rx1) eVar).pa();
            }
            vl9 vl9Var = this.i2;
            if (vl9Var.getDelegate() != null) {
                vl9Var.getDelegate().S();
            }
        }
    }

    @Override
    public final void p(zia ziaVar, jm9 jm9Var) {
        this.i2.i(ziaVar, jm9Var, false);
        an.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        vl9 vl9Var = this.i2;
        if (vl9Var.getDelegate() != null) {
            return vl9Var.getDelegate().S();
        }
        return false;
    }
}
