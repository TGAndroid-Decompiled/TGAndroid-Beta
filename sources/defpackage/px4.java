package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class px4 implements fk3 {
    public final b6 a;
    public final dl5 b;

    public px4(b6 b6Var, GroupCallMessage groupCallMessage) {
        dl5 dl5Var = new dl5(b6Var.getContext());
        this.b = dl5Var;
        dl5Var.setBackgroundColor(lq2.o(-16777216, 34));
        h7b h7bVar = dl5Var.w;
        h7bVar.setMaxLines(1);
        h7bVar.setSingleLine(true);
        h7bVar.setEllipsize(TextUtils.TruncateAt.END);
        dl5Var.set(groupCallMessage);
        dl5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(dl5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
