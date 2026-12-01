package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g63 extends i6a {
    public final a99 f2;
    public final e g2;
    public final k63 h2;

    public g63(k63 k63Var, e eVar, Context context, int i, boolean z, atb atbVar, a99 a99Var, e eVar2) {
        super(eVar, context, false, null, i, z, atbVar, 16);
        this.h2 = k63Var;
        this.f2 = a99Var;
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
        a99 a99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !a99Var.B0 && a99Var.getWindowType() != 13 && !dgc.h(eVar.getCurrentAccount()).p()) {
            try {
                rtVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new p31(rtVar, null).r(document, gl.T2(ue6.M0(2131743506, null)), ue6.M0(2131746752, null), new od2(this, (byte) 25)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                vl.g(dgc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            a99Var.i(view, obj, false);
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
                ((ov1) eVar).ea();
            }
            a99 a99Var = this.f2;
            if (a99Var.getDelegate() != null) {
                a99Var.getDelegate().l();
            }
        }
    }

    @Override
    public final void q(r5a r5aVar, o99 o99Var) {
        this.f2.i(r5aVar, o99Var, false);
        gl.u1(this.h2.c);
    }

    @Override
    public final boolean t() {
        a99 a99Var = this.f2;
        if (a99Var.getDelegate() != null) {
            return a99Var.getDelegate().l();
        }
        return false;
    }
}
