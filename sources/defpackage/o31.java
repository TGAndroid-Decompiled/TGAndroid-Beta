package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o31 implements jd9 {
    public final p31 a;

    public o31(p31 p31Var) {
        this.a = p31Var;
    }

    @Override
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        boolean z3;
        p31 p31Var = this.a;
        e eVar = p31Var.f;
        if (p31Var.e == null) {
            return;
        }
        long e = glc.h(eVar.getCurrentAccount()).e();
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
            bb7 bb7Var = new bb7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(yd9Var);
            eVar.getSendMessagesHelper().r0(bb7Var, arrayList, yd9Var, false, false, p31Var.f, null);
            i = message.id;
        }
        p31Var.j();
        e41.e();
        bm.g3(new n31(this, yd9Var, !z3, eVar.getCurrentAccount(), i), 300L);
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
