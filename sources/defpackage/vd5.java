package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class vd5 extends yd3 {
    public final xd5 F;

    public vd5(xd5 xd5Var) {
        this.F = xd5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(od9 od9Var) {
        ea9 ea9Var;
        wd5 wd5Var;
        xd5 xd5Var = this.F;
        ud5 ud5Var = xd5Var.T0;
        int b = od9Var.b();
        List list = ud5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ud5Var.c.get(b);
        }
        if (groupCallMessage != null && (ea9Var = groupCallMessage.visibleReaction) != null) {
            View view = od9Var.a;
            if ((view instanceof pd5) && (wd5Var = xd5Var.Y0) != null) {
                dd5 dd5Var = ((fb5) wd5Var).a;
                aa9 aa9Var = new aa9(dd5Var.getContext(), null, dd5Var.z1, (pd5) view, null, 0.0f, 0.0f, ea9Var, dd5Var.a, 1, false);
                aa9.B = aa9Var;
                x99 x99Var = aa9Var.i;
                x99Var.setTag(2131296593, 1);
                dd5Var.c.addView(x99Var);
                aa9Var.s = true;
                aa9Var.y = System.currentTimeMillis();
            }
        }
    }
}
