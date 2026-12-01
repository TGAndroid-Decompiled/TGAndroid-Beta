package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g63 extends e6a {
    public final w89 f2;
    public final e g2;
    public final k63 h2;

    public g63(k63 k63Var, e eVar, Context context, int i, boolean z, vsb vsbVar, w89 w89Var, e eVar2) {
        super(eVar, context, false, null, i, z, vsbVar, 16);
        this.h2 = k63Var;
        this.f2 = w89Var;
        this.g2 = eVar2;
    }

    @Override
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        rt rtVar = this.h2.c;
        w89 w89Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !w89Var.B0 && w89Var.getWindowType() != 13 && !yfc.h(eVar.getCurrentAccount()).p()) {
            try {
                rtVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new p31(rtVar, null).r(document, gl.T2(ue6.M0(2131743508, null)), ue6.M0(2131746754, null), new od2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                vl.g(yfc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            w89Var.i(view, obj, false);
            gl.u1(rtVar);
        }
    }

    @Override
    public final void p() {
        k63 k63Var = this.h2;
        if (!k63Var.w) {
            k63Var.w = true;
            if (!k63Var.d) {
                k63Var.b.updateViewLayout(k63Var.c, k63Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof ov1) {
                ((ov1) eVar).da();
            }
            w89 w89Var = this.f2;
            if (w89Var.getDelegate() != null) {
                w89Var.getDelegate().l();
            }
        }
    }

    @Override
    public final void q(n5a n5aVar, k99 k99Var) {
        this.f2.i(n5aVar, k99Var, false);
        gl.u1(this.h2.c);
    }

    @Override
    public final boolean t() {
        w89 w89Var = this.f2;
        if (w89Var.getDelegate() != null) {
            return w89Var.getDelegate().l();
        }
        return false;
    }
}
