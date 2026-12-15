package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o31 implements ld9 {
    public final p31 a;

    public o31(p31 p31Var) {
        this.a = p31Var;
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        boolean z3;
        p31 p31Var = this.a;
        e eVar = p31Var.f;
        if (p31Var.e == null) {
            return;
        }
        long e = ilc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof gw1) && ((gw1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < p31Var.e.size(); i2++) {
            int keyAt = p31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            db7 db7Var = new db7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ae9Var);
            eVar.getSendMessagesHelper().r0(db7Var, arrayList, ae9Var, false, false, p31Var.f, null);
            i = message.id;
        }
        p31Var.j();
        e41.e();
        bm.g3(new n31(this, ae9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
