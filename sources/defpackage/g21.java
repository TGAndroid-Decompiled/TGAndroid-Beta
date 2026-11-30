package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g21 implements v79 {
    public final h21 a;

    public g21(h21 h21Var) {
        this.a = h21Var;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        boolean z3;
        h21 h21Var = this.a;
        e eVar = h21Var.f;
        if (h21Var.e == null) {
            return;
        }
        long e = wec.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof cv1) && ((cv1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < h21Var.e.size(); i2++) {
            int keyAt = h21Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            a77 a77Var = new a77(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(k89Var);
            eVar.getSendMessagesHelper().r0(a77Var, arrayList, k89Var, false, false, h21Var.f, null);
            i = message.id;
        }
        h21Var.j();
        w21.e();
        hl.e3(new f21(this, k89Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
