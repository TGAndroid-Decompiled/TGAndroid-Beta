package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e31 implements r99 {
    public final f31 a;

    public e31(f31 f31Var) {
        this.a = f31Var;
    }

    @Override
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        boolean z3;
        f31 f31Var = this.a;
        e eVar = f31Var.f;
        if (f31Var.e == null) {
            return;
        }
        long e = ygc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof cw1) && ((cw1) eVar).a() == e) {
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
            u87 u87Var = new u87(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ga9Var);
            eVar.getSendMessagesHelper().r0(u87Var, arrayList, ga9Var, false, false, f31Var.f, null);
            i = message.id;
        }
        f31Var.j();
        u31.e();
        pl.f3(new d31(this, ga9Var, !z3, eVar.getCurrentAccount(), i), 300L);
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
