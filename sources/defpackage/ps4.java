package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class ps4 implements vg3 {
    public final b6 a;
    public final rd5 b;

    public ps4(b6 b6Var, GroupCallMessage groupCallMessage) {
        rd5 rd5Var = new rd5(b6Var.getContext());
        this.b = rd5Var;
        rd5Var.setBackgroundColor(mo2.o(-16777216, 34));
        lva lvaVar = rd5Var.w;
        lvaVar.setMaxLines(1);
        lvaVar.setSingleLine(true);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        rd5Var.set(groupCallMessage);
        rd5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(rd5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
