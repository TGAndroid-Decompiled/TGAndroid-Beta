package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class vb5 extends hd3 {
    public final xb5 F;

    public vb5(xb5 xb5Var) {
        this.F = xb5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(xa9 xa9Var) {
        l79 l79Var;
        wb5 wb5Var;
        xb5 xb5Var = this.F;
        ub5 ub5Var = xb5Var.T0;
        int b = xa9Var.b();
        List list = ub5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ub5Var.c.get(b);
        }
        if (groupCallMessage != null && (l79Var = groupCallMessage.visibleReaction) != null) {
            View view = xa9Var.a;
            if ((view instanceof pb5) && (wb5Var = xb5Var.Y0) != null) {
                db5 db5Var = ((f95) wb5Var).a;
                h79 h79Var = new h79(db5Var.getContext(), null, db5Var.D1, (pb5) view, null, 0.0f, 0.0f, l79Var, db5Var.a, 1, false);
                h79.B = h79Var;
                e79 e79Var = h79Var.i;
                e79Var.setTag(2131296593, 1);
                db5Var.c.addView(e79Var);
                h79Var.s = true;
                h79Var.y = System.currentTimeMillis();
            }
        }
    }
}
