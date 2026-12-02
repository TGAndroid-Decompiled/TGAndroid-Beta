package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k91 implements View.OnClickListener {
    public final byte a;
    public final ia1 b;

    public k91(ia1 ia1Var, byte b) {
        this.a = b;
        this.b = ia1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ia1 ia1Var = this.b;
                le2 g1 = ia1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ia1Var.getMessagesController().M0(l);
                ia1Var.M = M0;
                if (g1 != null) {
                    brc.l(M0, null, false, null, ia1Var.getParentActivity(), ia1Var, ia1Var.getAccountInstance());
                    return;
                }
                ia1Var.N = l;
                ia1Var.getMessagesController().d3(0, l.longValue(), true);
                return;
            default:
                ia1.k0(this.b);
                return;
        }
    }
}
