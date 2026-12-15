package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ng5 extends ve3 {
    public final pg5 F;

    public ng5(pg5 pg5Var) {
        this.F = pg5Var;
    }

    @Override
    public final float A(View view) {
        return 0.6f;
    }

    @Override
    public final void w(fh9 fh9Var) {
        yd9 yd9Var;
        og5 og5Var;
        pg5 pg5Var = this.F;
        mg5 mg5Var = pg5Var.T0;
        int b = fh9Var.b();
        List list = mg5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) mg5Var.c.get(b);
        }
        if (groupCallMessage != null && (yd9Var = groupCallMessage.visibleReaction) != null) {
            View view = fh9Var.a;
            if ((view instanceof hg5) && (og5Var = pg5Var.Y0) != null) {
                vf5 vf5Var = ((yd5) og5Var).a;
                ud9 ud9Var = new ud9(vf5Var.getContext(), null, vf5Var.z1, (hg5) view, null, 0.0f, 0.0f, yd9Var, vf5Var.a, 1, false);
                ud9.B = ud9Var;
                rd9 rd9Var = ud9Var.i;
                rd9Var.setTag(2131296593, 1);
                vf5Var.c.addView(rd9Var);
                ud9Var.s = true;
                ud9Var.y = System.currentTimeMillis();
            }
        }
    }
}
