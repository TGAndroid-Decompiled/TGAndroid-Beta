package defpackage;

import android.view.View;
public final class fa1 implements View.OnClickListener {
    public final byte a;
    public final ab1 b;

    public fa1(ab1 ab1Var, byte b) {
        this.a = b;
        this.b = ab1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ab1 ab1Var = this.b;
                oe2 i1 = ab1Var.getMessagesController().i1(l.longValue(), false, null);
                bxb O0 = ab1Var.getMessagesController().O0(l);
                ab1Var.P = O0;
                if (i1 != null) {
                    ulf.l(O0, null, false, null, ab1Var.getParentActivity(), ab1Var, ab1Var.getAccountInstance());
                    return;
                }
                ab1Var.Q = l;
                ab1Var.getMessagesController().h3(0, l.longValue(), true);
                return;
            default:
                ab1.s0(this.b);
                return;
        }
    }
}
