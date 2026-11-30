package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m81 implements View.OnClickListener {
    public final byte a;
    public final k91 b;

    public m81(k91 k91Var, byte b) {
        this.a = b;
        this.b = k91Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                k91 k91Var = this.b;
                ed2 g1 = k91Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = k91Var.getMessagesController().M0(l);
                k91Var.M = M0;
                if (g1 != null) {
                    yoc.l(M0, null, false, null, k91Var.getParentActivity(), k91Var, k91Var.getAccountInstance());
                    return;
                }
                k91Var.N = l;
                k91Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                k91.j0(this.b);
                return;
        }
    }
}
