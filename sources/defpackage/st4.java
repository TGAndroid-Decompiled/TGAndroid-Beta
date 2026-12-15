package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class st4 implements qh3 {
    public final b6 a;
    public final gg5 b;

    public st4(b6 b6Var, GroupCallMessage groupCallMessage) {
        gg5 gg5Var = new gg5(b6Var.getContext());
        this.b = gg5Var;
        gg5Var.setBackgroundColor(hp2.o(-16777216, 34));
        kza kzaVar = gg5Var.w;
        kzaVar.setMaxLines(1);
        kzaVar.setSingleLine(true);
        kzaVar.setEllipsize(TextUtils.TruncateAt.END);
        gg5Var.set(groupCallMessage);
        gg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(gg5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
