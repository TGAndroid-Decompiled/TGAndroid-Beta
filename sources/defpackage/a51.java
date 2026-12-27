package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a51 implements ul9 {
    public final b51 a;

    public a51(b51 b51Var) {
        this.a = b51Var;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        boolean z3;
        b51 b51Var = this.a;
        e eVar = b51Var.f;
        if (b51Var.e == null) {
            return;
        }
        long e = mfe.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof rx1) && ((rx1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < b51Var.e.size(); i2++) {
            int keyAt = b51Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            vh7 vh7Var = new vh7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(jm9Var);
            eVar.getSendMessagesHelper().r0(vh7Var, arrayList, jm9Var, false, false, b51Var.f, null);
            i = message.id;
        }
        b51Var.j();
        q51.e();
        an.i3(new z41(this, jm9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
