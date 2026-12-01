package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r21 implements v89 {
    public final s21 a;

    public r21(s21 s21Var) {
        this.a = s21Var;
    }

    @Override
    public final void j(View view, k99 k99Var, boolean z, boolean z2) {
        boolean z3;
        s21 s21Var = this.a;
        e eVar = s21Var.f;
        if (s21Var.e == null) {
            return;
        }
        long e = yfc.h(eVar.getCurrentAccount()).e();
        if ((eVar instanceof ov1) && ((ov1) eVar).a() == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 0;
        for (int i2 = 0; i2 < s21Var.e.size(); i2++) {
            int keyAt = s21Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            z77 z77Var = new z77(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(k99Var);
            eVar.getSendMessagesHelper().r0(z77Var, arrayList, k99Var, false, false, s21Var.f, null);
            i = message.id;
        }
        s21Var.j();
        h31.e();
        gl.e3(new q21(this, k99Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
