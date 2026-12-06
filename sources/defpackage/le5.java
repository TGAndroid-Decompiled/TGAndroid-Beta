package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class le5 extends ee3 {
    public final ne5 F;

    public le5(ne5 ne5Var) {
        this.F = ne5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(ef9 ef9Var) {
        wb9 wb9Var;
        me5 me5Var;
        ne5 ne5Var = this.F;
        ke5 ke5Var = ne5Var.T0;
        int b = ef9Var.b();
        List list = ke5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ke5Var.c.get(b);
        }
        if (groupCallMessage != null && (wb9Var = groupCallMessage.visibleReaction) != null) {
            View view = ef9Var.a;
            if ((view instanceof fe5) && (me5Var = ne5Var.Y0) != null) {
                td5 td5Var = ((vb5) me5Var).a;
                sb9 sb9Var = new sb9(td5Var.getContext(), null, td5Var.z1, (fe5) view, null, 0.0f, 0.0f, wb9Var, td5Var.a, 1, false);
                sb9.B = sb9Var;
                pb9 pb9Var = sb9Var.i;
                pb9Var.setTag(2131296593, 1);
                td5Var.c.addView(pb9Var);
                sb9Var.s = true;
                sb9Var.y = System.currentTimeMillis();
            }
        }
    }
}
