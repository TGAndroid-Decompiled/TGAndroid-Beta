package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e51 implements al9 {
    public final f51 a;

    public e51(f51 f51Var) {
        this.a = f51Var;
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
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        boolean z3;
        f51 f51Var = this.a;
        e eVar = f51Var.f;
        if (f51Var.e == null) {
            return;
        }
        long e = yuc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof wx1) && ((wx1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < f51Var.e.size(); i2++) {
            int keyAt = f51Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            qh7 qh7Var = new qh7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(pl9Var);
            eVar.getSendMessagesHelper().r0(qh7Var, arrayList, pl9Var, false, false, f51Var.f, null);
            i = message.id;
        }
        f51Var.j();
        u51.e();
        cn.h3(new d51(this, pl9Var, !z3, eVar.getCurrentAccount(), i), 300L);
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
