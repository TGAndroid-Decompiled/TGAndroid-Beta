package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pb1 implements View.OnClickListener {
    public final byte a;
    public final mc1 b;

    public pb1(mc1 mc1Var, byte b) {
        this.a = b;
        this.b = mc1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                mc1 mc1Var = this.b;
                fh2 h1 = mc1Var.getMessagesController().h1(l.longValue(), false, null);
                TLRPC.Chat N0 = mc1Var.getMessagesController().N0(l);
                mc1Var.P = N0;
                if (h1 != null) {
                    d8d.l(N0, null, false, null, mc1Var.getParentActivity(), mc1Var, mc1Var.getAccountInstance());
                    return;
                }
                mc1Var.Q = l;
                mc1Var.getMessagesController().i3(0, l.longValue(), true);
                return;
            default:
                mc1.r0(this.b);
                return;
        }
    }
}
