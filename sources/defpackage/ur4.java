package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ur4 implements bg3 {
    public final b6 a;
    public final vc5 b;

    public ur4(b6 b6Var, GroupCallMessage groupCallMessage) {
        vc5 vc5Var = new vc5(b6Var.getContext());
        this.b = vc5Var;
        vc5Var.setBackgroundColor(yn2.o(-16777216, 34));
        oua ouaVar = vc5Var.w;
        ouaVar.setMaxLines(1);
        ouaVar.setSingleLine(true);
        ouaVar.setEllipsize(TextUtils.TruncateAt.END);
        vc5Var.set(groupCallMessage);
        vc5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(vc5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
