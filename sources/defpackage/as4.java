package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class as4 implements pg3 {
    public final c6 a;
    public final ce5 b;

    public as4(c6 c6Var, GroupCallMessage groupCallMessage) {
        ce5 ce5Var = new ce5(c6Var.getContext());
        this.b = ce5Var;
        ce5Var.setBackgroundColor(en2.p(-16777216, 34));
        ysa ysaVar = ce5Var.w;
        ysaVar.setMaxLines(1);
        ysaVar.setSingleLine(true);
        ysaVar.setEllipsize(TextUtils.TruncateAt.END);
        ce5Var.set(groupCallMessage);
        ce5Var.setAlpha(0.0f);
        this.a = c6Var;
        c6Var.addView(ce5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
