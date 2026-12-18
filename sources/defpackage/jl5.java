package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class jl5 extends pg3 {
    public final ll5 F;

    public jl5(ll5 ll5Var) {
        this.F = ll5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(co9 co9Var) {
        vk9 vk9Var;
        kl5 kl5Var;
        ll5 ll5Var = this.F;
        il5 il5Var = ll5Var.W0;
        int b = co9Var.b();
        List list = il5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) il5Var.c.get(b);
        }
        if (groupCallMessage != null && (vk9Var = groupCallMessage.visibleReaction) != null) {
            View view = co9Var.a;
            if ((view instanceof dl5) && (kl5Var = ll5Var.b1) != null) {
                rk5 rk5Var = ((ti5) kl5Var).a;
                rk9 rk9Var = new rk9(rk5Var.getContext(), null, rk5Var.C1, (dl5) view, null, 0.0f, 0.0f, vk9Var, rk5Var.a, 1, false);
                rk9.B = rk9Var;
                ok9 ok9Var = rk9Var.i;
                ok9Var.setTag(2131296593, 1);
                rk5Var.c.addView(ok9Var);
                rk9Var.s = true;
                rk9Var.y = System.currentTimeMillis();
            }
        }
    }
}
