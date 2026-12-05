package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e31 implements ya9 {
    public final f31 a;

    public e31(f31 f31Var) {
        this.a = f31Var;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        boolean z3;
        f31 f31Var = this.a;
        e eVar = f31Var.f;
        if (f31Var.e == null) {
            return;
        }
        long e = nic.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof bw1) && ((bw1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < f31Var.e.size(); i2++) {
            int keyAt = f31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            e97 e97Var = new e97(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(nb9Var);
            eVar.getSendMessagesHelper().r0(e97Var, arrayList, nb9Var, false, false, f31Var.f, null);
            i = message.id;
        }
        f31Var.j();
        u31.e();
        pl.f3(new d31(this, nb9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean k() {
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
    public final void s() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
