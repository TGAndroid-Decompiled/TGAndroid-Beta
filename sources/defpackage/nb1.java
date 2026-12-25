package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nb1 implements View.OnClickListener {
    public final byte a;
    public final kc1 b;

    public nb1(kc1 kc1Var, byte b) {
        this.a = b;
        this.b = kc1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                kc1 kc1Var = this.b;
                dh2 i1 = kc1Var.getMessagesController().i1(l.longValue(), false, null);
                TLRPC.Chat O0 = kc1Var.getMessagesController().O0(l);
                kc1Var.P = O0;
                if (i1 != null) {
                    t6d.l(O0, null, false, null, kc1Var.getParentActivity(), kc1Var, kc1Var.getAccountInstance());
                    return;
                }
                kc1Var.Q = l;
                kc1Var.getMessagesController().j3(0, l.longValue(), true);
                return;
            default:
                kc1.r0(this.b);
                return;
        }
    }
}
