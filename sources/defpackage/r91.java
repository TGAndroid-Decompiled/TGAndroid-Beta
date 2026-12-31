package defpackage;

import android.view.View;
public final class r91 implements View.OnClickListener {
    public final byte a;
    public final la1 b;

    public r91(la1 la1Var, byte b) {
        this.a = b;
        this.b = la1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                la1 la1Var = this.b;
                ed2 i1 = la1Var.getMessagesController().i1(l.longValue(), false, null);
                iqb O0 = la1Var.getMessagesController().O0(l);
                la1Var.P = O0;
                if (i1 != null) {
                    pei.l(O0, null, false, null, la1Var.getParentActivity(), la1Var, la1Var.getAccountInstance());
                    return;
                }
                la1Var.Q = l;
                la1Var.getMessagesController().h3(0, l.longValue(), true);
                return;
            default:
                la1.r0(this.b);
                return;
        }
    }
}
