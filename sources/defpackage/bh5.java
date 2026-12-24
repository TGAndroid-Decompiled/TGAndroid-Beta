package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class bh5 extends qe3 {
    public final dh5 F;

    public bh5(dh5 dh5Var) {
        this.F = dh5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(cj9 cj9Var) {
        vf9 vf9Var;
        ch5 ch5Var;
        dh5 dh5Var = this.F;
        ah5 ah5Var = dh5Var.T0;
        int b = cj9Var.b();
        List list = ah5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ah5Var.c.get(b);
        }
        if (groupCallMessage != null && (vf9Var = groupCallMessage.visibleReaction) != null) {
            View view = cj9Var.a;
            if ((view instanceof vg5) && (ch5Var = dh5Var.Y0) != null) {
                jg5 jg5Var = ((ke5) ch5Var).a;
                rf9 rf9Var = new rf9(jg5Var.getContext(), null, jg5Var.z1, (vg5) view, null, 0.0f, 0.0f, vf9Var, jg5Var.a, 1, false);
                rf9.B = rf9Var;
                of9 of9Var = rf9Var.i;
                of9Var.setTag(2131296593, 1);
                jg5Var.c.addView(of9Var);
                rf9Var.s = true;
                rf9Var.y = System.currentTimeMillis();
            }
        }
    }
}
