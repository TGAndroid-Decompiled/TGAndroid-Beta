package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g41 implements gk9 {
    public final h41 a;

    public g41(h41 h41Var) {
        this.a = h41Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        boolean z3;
        h41 h41Var = this.a;
        e eVar = h41Var.f;
        if (h41Var.e == null) {
            return;
        }
        long e = ztc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof zw1) && ((zw1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < h41Var.e.size(); i2++) {
            int keyAt = h41Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            ug7 ug7Var = new ug7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(vk9Var);
            eVar.getSendMessagesHelper().r0(ug7Var, arrayList, vk9Var, false, false, h41Var.f, null);
            i = message.id;
        }
        h41Var.j();
        w41.e();
        cm.g3(new f41(this, vk9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final void O() {
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
