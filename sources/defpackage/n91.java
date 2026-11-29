package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class n91 implements View.OnClickListener {
    public final byte a;
    public final ka1 b;

    public n91(ka1 ka1Var, byte b) {
        this.a = b;
        this.b = ka1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ka1 ka1Var = this.b;
                be2 h1 = ka1Var.getMessagesController().h1(l.longValue(), false, null);
                TLRPC.Chat N0 = ka1Var.getMessagesController().N0(l);
                ka1Var.M = N0;
                if (h1 != null) {
                    aoc.l(N0, null, false, null, ka1Var.getParentActivity(), ka1Var, ka1Var.getAccountInstance());
                    return;
                }
                ka1Var.N = l;
                ka1Var.getMessagesController().f3(0, l.longValue(), true);
                return;
            default:
                ka1.k0(this.b);
                return;
        }
    }
}
