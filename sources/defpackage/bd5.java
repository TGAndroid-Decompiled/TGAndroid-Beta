package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class bd5 extends fd3 {
    public final dd5 F;

    public bd5(dd5 dd5Var) {
        this.F = dd5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(vc9 vc9Var) {
        k99 k99Var;
        cd5 cd5Var;
        dd5 dd5Var = this.F;
        ad5 ad5Var = dd5Var.T0;
        int b = vc9Var.b();
        List list = ad5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ad5Var.c.get(b);
        }
        if (groupCallMessage != null && (k99Var = groupCallMessage.visibleReaction) != null) {
            View view = vc9Var.a;
            if ((view instanceof vc5) && (cd5Var = dd5Var.Y0) != null) {
                jc5 jc5Var = ((la5) cd5Var).a;
                g99 g99Var = new g99(jc5Var.getContext(), null, jc5Var.z1, (vc5) view, null, 0.0f, 0.0f, k99Var, jc5Var.a, 1, false);
                g99.B = g99Var;
                d99 d99Var = g99Var.i;
                d99Var.setTag(2131296593, 1);
                jc5Var.c.addView(d99Var);
                g99Var.s = true;
                g99Var.y = System.currentTimeMillis();
            }
        }
    }
}
