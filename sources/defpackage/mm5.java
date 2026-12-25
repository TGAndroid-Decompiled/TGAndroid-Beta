package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class mm5 extends rh3 {
    public final om5 F;

    public mm5(om5 om5Var) {
        this.F = om5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(vo9 vo9Var) {
        pl9 pl9Var;
        nm5 nm5Var;
        om5 om5Var = this.F;
        lm5 lm5Var = om5Var.W0;
        int b = vo9Var.b();
        List list = lm5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) lm5Var.c.get(b);
        }
        if (groupCallMessage != null && (pl9Var = groupCallMessage.visibleReaction) != null) {
            View view = vo9Var.a;
            if ((view instanceof gm5) && (nm5Var = om5Var.b1) != null) {
                ul5 ul5Var = ((wj5) nm5Var).a;
                ll9 ll9Var = new ll9(ul5Var.getContext(), null, ul5Var.C1, (gm5) view, null, 0.0f, 0.0f, pl9Var, ul5Var.a, 1, false);
                ll9.B = ll9Var;
                il9 il9Var = ll9Var.i;
                il9Var.setTag(2131296593, 1);
                ul5Var.c.addView(il9Var);
                ll9Var.s = true;
                ll9Var.y = System.currentTimeMillis();
            }
        }
    }
}
