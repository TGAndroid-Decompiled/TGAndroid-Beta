package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class tt4 implements qh3 {
    public final b6 a;
    public final jg5 b;

    public tt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        jg5 jg5Var = new jg5(b6Var.getContext());
        this.b = jg5Var;
        jg5Var.setBackgroundColor(hp2.o(-16777216, 34));
        nza nzaVar = jg5Var.w;
        nzaVar.setMaxLines(1);
        nzaVar.setSingleLine(true);
        nzaVar.setEllipsize(TextUtils.TruncateAt.END);
        jg5Var.set(groupCallMessage);
        jg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(jg5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
