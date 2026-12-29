package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class fh5 extends re3 {
    public final hh5 F;

    public fh5(hh5 hh5Var) {
        this.F = hh5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(ci9 ci9Var) {
        af9 af9Var;
        gh5 gh5Var;
        hh5 hh5Var = this.F;
        eh5 eh5Var = hh5Var.W0;
        int b = ci9Var.b();
        List list = eh5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) eh5Var.c.get(b);
        }
        if (groupCallMessage != null && (af9Var = groupCallMessage.visibleReaction) != null) {
            View view = ci9Var.a;
            if ((view instanceof zg5) && (gh5Var = hh5Var.b1) != null) {
                og5 og5Var = ((df5) gh5Var).a;
                we9 we9Var = new we9(og5Var.getContext(), null, og5Var.C1, (zg5) view, null, 0.0f, 0.0f, af9Var, og5Var.a, 1, false);
                we9.B = we9Var;
                te9 te9Var = we9Var.i;
                te9Var.setTag(2131296593, 1);
                og5Var.c.addView(te9Var);
                we9Var.s = true;
                we9Var.y = System.currentTimeMillis();
            }
        }
    }
}
