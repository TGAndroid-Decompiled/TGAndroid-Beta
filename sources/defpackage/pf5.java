package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class pf5 extends je3 {
    public final rf5 F;

    public pf5(rf5 rf5Var) {
        this.F = rf5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(ig9 ig9Var) {
        bd9 bd9Var;
        qf5 qf5Var;
        rf5 rf5Var = this.F;
        of5 of5Var = rf5Var.T0;
        int b = ig9Var.b();
        List list = of5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) of5Var.c.get(b);
        }
        if (groupCallMessage != null && (bd9Var = groupCallMessage.visibleReaction) != null) {
            View view = ig9Var.a;
            if ((view instanceof jf5) && (qf5Var = rf5Var.Y0) != null) {
                xe5 xe5Var = ((ad5) qf5Var).a;
                xc9 xc9Var = new xc9(xe5Var.getContext(), null, xe5Var.z1, (jf5) view, null, 0.0f, 0.0f, bd9Var, xe5Var.a, 1, false);
                xc9.B = xc9Var;
                uc9 uc9Var = xc9Var.i;
                uc9Var.setTag(2131296593, 1);
                xe5Var.c.addView(uc9Var);
                xc9Var.s = true;
                xc9Var.y = System.currentTimeMillis();
            }
        }
    }
}
