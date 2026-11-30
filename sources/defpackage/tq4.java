package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class tq4 implements ef3 {
    public final b6 a;
    public final ta5 b;

    public tq4(b6 b6Var, GroupCallMessage groupCallMessage) {
        ta5 ta5Var = new ta5(b6Var.getContext());
        this.b = ta5Var;
        ta5Var.setBackgroundColor(en2.o(-16777216, 34));
        fsa fsaVar = ta5Var.w;
        fsaVar.setMaxLines(1);
        fsaVar.setSingleLine(true);
        fsaVar.setEllipsize(TextUtils.TruncateAt.END);
        ta5Var.set(groupCallMessage);
        ta5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(ta5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
