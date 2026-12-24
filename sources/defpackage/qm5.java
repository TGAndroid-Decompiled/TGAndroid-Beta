package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class qm5 extends th3 {
    public final sm5 F;

    public qm5(sm5 sm5Var) {
        this.F = sm5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(vp9 vp9Var) {
        pm9 pm9Var;
        rm5 rm5Var;
        sm5 sm5Var = this.F;
        pm5 pm5Var = sm5Var.W0;
        int b = vp9Var.b();
        List list = pm5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) pm5Var.c.get(b);
        }
        if (groupCallMessage != null && (pm9Var = groupCallMessage.visibleReaction) != null) {
            View view = vp9Var.a;
            if ((view instanceof km5) && (rm5Var = sm5Var.b1) != null) {
                yl5 yl5Var = ((ak5) rm5Var).a;
                lm9 lm9Var = new lm9(yl5Var.getContext(), null, yl5Var.C1, (km5) view, null, 0.0f, 0.0f, pm9Var, yl5Var.a, 1, false);
                lm9.B = lm9Var;
                im9 im9Var = lm9Var.i;
                im9Var.setTag(2131296593, 1);
                yl5Var.c.addView(im9Var);
                lm9Var.s = true;
                lm9Var.y = System.currentTimeMillis();
            }
        }
    }
}
