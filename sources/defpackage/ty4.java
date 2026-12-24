package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ty4 implements kl3 {
    public final b6 a;
    public final km5 b;

    public ty4(b6 b6Var, GroupCallMessage groupCallMessage) {
        km5 km5Var = new km5(b6Var.getContext());
        this.b = km5Var;
        km5Var.setBackgroundColor(or2.p(-16777216, 34));
        e9b e9bVar = km5Var.w;
        e9bVar.setMaxLines(1);
        e9bVar.setSingleLine(true);
        e9bVar.setEllipsize(TextUtils.TruncateAt.END);
        km5Var.set(groupCallMessage);
        km5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(km5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
