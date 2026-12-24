package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g51 implements am9 {
    public final h51 a;

    public g51(h51 h51Var) {
        this.a = h51Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        boolean z3;
        h51 h51Var = this.a;
        e eVar = h51Var.f;
        if (h51Var.e == null) {
            return;
        }
        long e = hwc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof yx1) && ((yx1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < h51Var.e.size(); i2++) {
            int keyAt = h51Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            fi7 fi7Var = new fi7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(pm9Var);
            eVar.getSendMessagesHelper().r0(fi7Var, arrayList, pm9Var, false, false, h51Var.f, null);
            i = message.id;
        }
        h51Var.j();
        w51.e();
        cn.h3(new f51(this, pm9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
