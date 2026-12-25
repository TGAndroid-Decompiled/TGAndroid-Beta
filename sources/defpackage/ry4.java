package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ry4 implements il3 {
    public final b6 a;
    public final gm5 b;

    public ry4(b6 b6Var, GroupCallMessage groupCallMessage) {
        gm5 gm5Var = new gm5(b6Var.getContext());
        this.b = gm5Var;
        gm5Var.setBackgroundColor(mr2.p(-16777216, 34));
        f8b f8bVar = gm5Var.w;
        f8bVar.setMaxLines(1);
        f8bVar.setSingleLine(true);
        f8bVar.setEllipsize(TextUtils.TruncateAt.END);
        gm5Var.set(groupCallMessage);
        gm5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(gm5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
