package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class nu4 implements gi3 {
    public final a6 a;
    public final xg5 b;

    public nu4(a6 a6Var, GroupCallMessage groupCallMessage) {
        xg5 xg5Var = new xg5(a6Var.getContext());
        this.b = xg5Var;
        xg5Var.setBackgroundColor(ro2.p(-16777216, 34));
        vxa vxaVar = xg5Var.w;
        vxaVar.setMaxLines(1);
        vxaVar.setSingleLine(true);
        vxaVar.setEllipsize(TextUtils.TruncateAt.END);
        xg5Var.set(groupCallMessage);
        xg5Var.setAlpha(0.0f);
        this.a = a6Var;
        a6Var.addView(xg5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
