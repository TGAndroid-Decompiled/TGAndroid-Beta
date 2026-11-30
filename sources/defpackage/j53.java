package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class j53 extends y3a {
    public final q69 f2;
    public final e g2;
    public final n53 h2;

    public j53(n53 n53Var, e eVar, Context context, int i, boolean z, kqb kqbVar, q69 q69Var, e eVar2) {
        super(eVar, context, false, null, i, z, kqbVar, 16);
        this.h2 = n53Var;
        this.f2 = q69Var;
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
        q69 q69Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !q69Var.B0 && q69Var.getWindowType() != 13 && !pdc.h(eVar.getCurrentAccount()).p()) {
            try {
                stVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new e31(stVar, null).r(document, gl.T2(sc6.M0(2131743508, null)), sc6.M0(2131746754, null), new ee2(this, (byte) 23)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                vl.g(pdc.t0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            q69Var.i(view, obj, false);
            gl.u1(stVar);
        }
    }

    @Override
    public final void p() {
        n53 n53Var = this.h2;
        if (!n53Var.w) {
            n53Var.w = true;
            if (!n53Var.d) {
                n53Var.b.updateViewLayout(n53Var.c, n53Var.b(true));
            }
            e eVar = this.g2;
            if (eVar instanceof cv1) {
                ((cv1) eVar).ea();
            }
            q69 q69Var = this.f2;
            if (q69Var.getDelegate() != null) {
                q69Var.getDelegate().c();
            }
        }
    }

    @Override
    public final void q(h3a h3aVar, e79 e79Var) {
        this.f2.i(h3aVar, e79Var, false);
        gl.u1(this.h2.c);
    }

    @Override
    public final boolean t() {
        q69 q69Var = this.f2;
        if (q69Var.getDelegate() != null) {
            return q69Var.getDelegate().c();
        }
        return false;
    }
}
