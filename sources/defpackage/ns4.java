package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ns4 implements ug3 {
    public final b6 a;
    public final pd5 b;

    public ns4(b6 b6Var, GroupCallMessage groupCallMessage) {
        pd5 pd5Var = new pd5(b6Var.getContext());
        this.b = pd5Var;
        pd5Var.setBackgroundColor(lo2.o(-16777216, 34));
        kva kvaVar = pd5Var.w;
        kvaVar.setMaxLines(1);
        kvaVar.setSingleLine(true);
        kvaVar.setEllipsize(TextUtils.TruncateAt.END);
        pd5Var.set(groupCallMessage);
        pd5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(pd5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
