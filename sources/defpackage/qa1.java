package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qa1 implements View.OnClickListener {
    public final byte a;
    public final nb1 b;

    public qa1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                nb1 nb1Var = this.b;
                bg2 g1 = nb1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = nb1Var.getMessagesController().M0(l);
                nb1Var.P = M0;
                if (g1 != null) {
                    u5d.l(M0, null, false, null, nb1Var.getParentActivity(), nb1Var, nb1Var.getAccountInstance());
                    return;
                }
                nb1Var.Q = l;
                nb1Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                nb1.r0(this.b);
                return;
        }
    }
}
