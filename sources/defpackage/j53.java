package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j53 extends q5a {
    public final c99 i2;
    public final e j2;
    public final n53 k2;

    public j53(n53 n53Var, e eVar, Context context, int i, boolean z, wue wueVar, c99 c99Var, e eVar2) {
        super(eVar, context, false, null, i, z, wueVar, 16);
        this.k2 = n53Var;
        this.i2 = c99Var;
        this.j2 = eVar2;
    }

    @Override
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        long longValue;
        o2a o2aVar = this.k2.c;
        c99 c99Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !c99Var.E0 && c99Var.getWindowType() != 13 && !zhf.h(eVar.getCurrentAccount()).p()) {
            try {
                o2aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new j41(o2aVar, null).r(document, pm.X2(rf6.M0(2131743274, null)), rf6.M0(2131746566, null), new p92(this, (byte) 27)).j();
        } else if (l == null && document == null) {
        } else {
            if (document != null) {
                en.g(zhf.w0).e(document);
            }
            if (l == null) {
                longValue = document.id;
            } else {
                longValue = l.longValue();
            }
            ?? obj = new Object();
            obj.g = longValue;
            obj.h = longValue;
            c99Var.i(view, obj, false);
            pm.x1(o2aVar);
        }
    }

    @Override
    public final void o() {
        n53 n53Var = this.k2;
        if (!n53Var.w) {
            n53Var.w = true;
            if (!n53Var.d) {
                n53Var.b.updateViewLayout(n53Var.c, n53Var.b(true));
            }
            e eVar = this.j2;
            if (eVar instanceof wu1) {
                ((wu1) eVar).pa();
            }
            c99 c99Var = this.i2;
            if (c99Var.getDelegate() != null) {
                c99Var.getDelegate().C0();
            }
        }
    }

    @Override
    public final void p(z4a z4aVar, p99 p99Var) {
        this.i2.i(z4aVar, p99Var, false);
        pm.x1(this.k2.c);
    }

    @Override
    public final boolean s() {
        c99 c99Var = this.i2;
        if (c99Var.getDelegate() != null) {
            return c99Var.getDelegate().C0();
        }
        return false;
    }
}
