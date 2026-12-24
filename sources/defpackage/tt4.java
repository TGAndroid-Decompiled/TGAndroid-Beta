package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class tt4 implements nh3 {
    public final b6 a;
    public final vg5 b;

    public tt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        vg5 vg5Var = new vg5(b6Var.getContext());
        this.b = vg5Var;
        vg5Var.setBackgroundColor(fp2.p(-16777216, 34));
        j1b j1bVar = vg5Var.w;
        j1bVar.setMaxLines(1);
        j1bVar.setSingleLine(true);
        j1bVar.setEllipsize(TextUtils.TruncateAt.END);
        vg5Var.set(groupCallMessage);
        vg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(vg5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
