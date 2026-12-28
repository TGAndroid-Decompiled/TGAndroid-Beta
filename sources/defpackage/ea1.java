package defpackage;

import android.view.View;
public final class ea1 implements View.OnClickListener {
    public final byte a;
    public final za1 b;

    public ea1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                za1 za1Var = this.b;
                ne2 i1 = za1Var.getMessagesController().i1(l.longValue(), false, null);
                tub O0 = za1Var.getMessagesController().O0(l);
                za1Var.P = O0;
                if (i1 != null) {
                    yhf.l(O0, null, false, null, za1Var.getParentActivity(), za1Var, za1Var.getAccountInstance());
                    return;
                }
                za1Var.Q = l;
                za1Var.getMessagesController().j3(0, l.longValue(), true);
                return;
            default:
                za1.s0(this.b);
                return;
        }
    }
}
