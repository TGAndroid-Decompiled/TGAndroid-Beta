package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class aa3 extends xia {
    public final bl9 i2;
    public final e j2;
    public final ea3 k2;

    public aa3(ea3 ea3Var, e eVar, Context context, int i, boolean z, z6c z6cVar, bl9 bl9Var, e eVar2) {
        super(eVar, context, false, null, i, z, z6cVar, 16);
        this.k2 = ea3Var;
        this.i2 = bl9Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        xfa xfaVar = this.k2.c;
        bl9 bl9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !bl9Var.E0 && bl9Var.getWindowType() != 13 && !yuc.h(eVar.getCurrentAccount()).p()) {
            try {
                xfaVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new b61(xfaVar, null).r(document, cn.W2(uo6.M0(2131743310, null)), uo6.M0(2131746599, null), new dd2(this, (byte) 27)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                rn.g(yuc.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            bl9Var.i(view, obj, false);
            cn.x1(xfaVar);
        }
    }

    @Override
    public final void o() {
        ea3 ea3Var = this.k2;
        if (!ea3Var.w) {
            ea3Var.w = true;
            if (!ea3Var.d) {
                ea3Var.b.updateViewLayout(ea3Var.c, ea3Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof wx1) {
                ((wx1) eVar).ma();
            }
            bl9 bl9Var = this.i2;
            if (bl9Var.getDelegate() != null) {
                bl9Var.getDelegate().A();
            }
        }
    }

    @Override
    public final void p(gia giaVar, pl9 pl9Var) {
        this.i2.i(giaVar, pl9Var, false);
        cn.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        bl9 bl9Var = this.i2;
        if (bl9Var.getDelegate() != null) {
            return bl9Var.getDelegate().A();
        }
        return false;
    }
}
