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
    public final void w(zc9 zc9Var) {
        o99 o99Var;
        cd5 cd5Var;
        dd5 dd5Var = this.F;
        ad5 ad5Var = dd5Var.T0;
        int b = zc9Var.b();
        List list = ad5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ad5Var.c.get(b);
        }
        if (groupCallMessage != null && (o99Var = groupCallMessage.visibleReaction) != null) {
            View view = zc9Var.a;
            if ((view instanceof vc5) && (cd5Var = dd5Var.Y0) != null) {
                jc5 jc5Var = ((la5) cd5Var).a;
                k99 k99Var = new k99(jc5Var.getContext(), null, jc5Var.z1, (vc5) view, null, 0.0f, 0.0f, o99Var, jc5Var.a, 1, false);
                k99.B = k99Var;
                h99 h99Var = k99Var.i;
                h99Var.setTag(2131296593, 1);
                jc5Var.c.addView(h99Var);
                k99Var.s = true;
                k99Var.y = System.currentTimeMillis();
            }
        }
    }
}
