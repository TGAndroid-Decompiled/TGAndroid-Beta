package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class dt4 implements eh3 {
    public final b6 a;
    public final jf5 b;

    public dt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        jf5 jf5Var = new jf5(b6Var.getContext());
        this.b = jf5Var;
        jf5Var.setBackgroundColor(vo2.o(-16777216, 34));
        xxa xxaVar = jf5Var.w;
        xxaVar.setMaxLines(1);
        xxaVar.setSingleLine(true);
        xxaVar.setEllipsize(TextUtils.TruncateAt.END);
        jf5Var.set(groupCallMessage);
        jf5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(jf5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
