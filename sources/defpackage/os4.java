package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class os4 implements ug3 {
    public final b6 a;
    public final qd5 b;

    public os4(b6 b6Var, GroupCallMessage groupCallMessage) {
        qd5 qd5Var = new qd5(b6Var.getContext());
        this.b = qd5Var;
        qd5Var.setBackgroundColor(lo2.o(-16777216, 34));
        lva lvaVar = qd5Var.w;
        lvaVar.setMaxLines(1);
        lvaVar.setSingleLine(true);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        qd5Var.set(groupCallMessage);
        qd5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(qd5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
