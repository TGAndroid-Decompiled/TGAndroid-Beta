package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class pf5 extends he3 {
    public final rf5 F;

    public pf5(rf5 rf5Var) {
        this.F = rf5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(zf9 zf9Var) {
        sc9 sc9Var;
        qf5 qf5Var;
        rf5 rf5Var = this.F;
        of5 of5Var = rf5Var.T0;
        int b = zf9Var.b();
        List list = of5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) of5Var.c.get(b);
        }
        if (groupCallMessage != null && (sc9Var = groupCallMessage.visibleReaction) != null) {
            View view = zf9Var.a;
            if ((view instanceof jf5) && (qf5Var = rf5Var.Y0) != null) {
                xe5 xe5Var = ((ad5) qf5Var).a;
                oc9 oc9Var = new oc9(xe5Var.getContext(), null, xe5Var.z1, (jf5) view, null, 0.0f, 0.0f, sc9Var, xe5Var.a, 1, false);
                oc9.B = oc9Var;
                lc9 lc9Var = oc9Var.i;
                lc9Var.setTag(2131296593, 1);
                xe5Var.c.addView(lc9Var);
                oc9Var.s = true;
                oc9Var.y = System.currentTimeMillis();
            }
        }
    }
}
