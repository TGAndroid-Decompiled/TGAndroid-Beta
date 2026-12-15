package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class pg5 extends ve3 {
    public final rg5 F;

    public pg5(rg5 rg5Var) {
        this.F = rg5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(hh9 hh9Var) {
        ae9 ae9Var;
        qg5 qg5Var;
        rg5 rg5Var = this.F;
        og5 og5Var = rg5Var.T0;
        int b = hh9Var.b();
        List list = og5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) og5Var.c.get(b);
        }
        if (groupCallMessage != null && (ae9Var = groupCallMessage.visibleReaction) != null) {
            View view = hh9Var.a;
            if ((view instanceof jg5) && (qg5Var = rg5Var.Y0) != null) {
                xf5 xf5Var = ((ae5) qg5Var).a;
                wd9 wd9Var = new wd9(xf5Var.getContext(), null, xf5Var.z1, (jg5) view, null, 0.0f, 0.0f, ae9Var, xf5Var.a, 1, false);
                wd9.B = wd9Var;
                td9 td9Var = wd9Var.i;
                td9Var.setTag(2131296593, 1);
                xf5Var.c.addView(td9Var);
                wd9Var.s = true;
                wd9Var.y = System.currentTimeMillis();
            }
        }
    }
}
