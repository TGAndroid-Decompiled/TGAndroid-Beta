package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class fe5 extends yd3 {
    public final he5 F;

    public fe5(he5 he5Var) {
        this.F = he5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(ue9 ue9Var) {
        nb9 nb9Var;
        ge5 ge5Var;
        he5 he5Var = this.F;
        ee5 ee5Var = he5Var.T0;
        int b = ue9Var.b();
        List list = ee5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ee5Var.c.get(b);
        }
        if (groupCallMessage != null && (nb9Var = groupCallMessage.visibleReaction) != null) {
            View view = ue9Var.a;
            if ((view instanceof zd5) && (ge5Var = he5Var.Y0) != null) {
                nd5 nd5Var = ((pb5) ge5Var).a;
                jb9 jb9Var = new jb9(nd5Var.getContext(), null, nd5Var.z1, (zd5) view, null, 0.0f, 0.0f, nb9Var, nd5Var.a, 1, false);
                jb9.B = jb9Var;
                gb9 gb9Var = jb9Var.i;
                gb9Var.setTag(2131296593, 1);
                nd5Var.c.addView(gb9Var);
                jb9Var.s = true;
                jb9Var.y = System.currentTimeMillis();
            }
        }
    }
}
