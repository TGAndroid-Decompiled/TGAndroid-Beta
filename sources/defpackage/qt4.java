package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class qt4 implements qh3 {
    public final b6 a;
    public final eg5 b;

    public qt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        eg5 eg5Var = new eg5(b6Var.getContext());
        this.b = eg5Var;
        eg5Var.setBackgroundColor(hp2.o(-16777216, 34));
        hza hzaVar = eg5Var.w;
        hzaVar.setMaxLines(1);
        hzaVar.setSingleLine(true);
        hzaVar.setEllipsize(TextUtils.TruncateAt.END);
        eg5Var.set(groupCallMessage);
        eg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(eg5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
