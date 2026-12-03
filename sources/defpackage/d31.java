package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d31 implements p99 {
    public final e31 a;

    public d31(e31 e31Var) {
        this.a = e31Var;
    }

    @Override
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        boolean z3;
        e31 e31Var = this.a;
        e eVar = e31Var.f;
        if (e31Var.e == null) {
            return;
        }
        long e = xgc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof bw1) && ((bw1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < e31Var.e.size(); i2++) {
            int keyAt = e31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            s87 s87Var = new s87(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ea9Var);
            eVar.getSendMessagesHelper().r0(s87Var, arrayList, ea9Var, false, false, e31Var.f, null);
            i = message.id;
        }
        e31Var.j();
        t31.e();
        ol.e3(new c31(this, ea9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
