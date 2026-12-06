package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class q91 implements View.OnClickListener {
    public final byte a;
    public final oa1 b;

    public q91(oa1 oa1Var, byte b) {
        this.a = b;
        this.b = oa1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                oa1 oa1Var = this.b;
                qe2 g1 = oa1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = oa1Var.getMessagesController().M0(l);
                oa1Var.M = M0;
                if (g1 != null) {
                    xsc.l(M0, null, false, null, oa1Var.getParentActivity(), oa1Var, oa1Var.getAccountInstance());
                    return;
                }
                oa1Var.N = l;
                oa1Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                oa1.k0(this.b);
                return;
        }
    }
}
