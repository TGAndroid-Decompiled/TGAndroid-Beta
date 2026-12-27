package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jb1 implements View.OnClickListener {
    public final byte a;
    public final gc1 b;

    public jb1(gc1 gc1Var, byte b) {
        this.a = b;
        this.b = gc1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                gc1 gc1Var = this.b;
                wg2 i1 = gc1Var.getMessagesController().i1(l.longValue(), false, null);
                TLRPC.Chat O0 = gc1Var.getMessagesController().O0(l);
                gc1Var.P = O0;
                if (i1 != null) {
                    lre.l(O0, null, false, null, gc1Var.getParentActivity(), gc1Var, gc1Var.getAccountInstance());
                    return;
                }
                gc1Var.Q = l;
                gc1Var.getMessagesController().j3(0, l.longValue(), true);
                return;
            default:
                gc1.s0(this.b);
                return;
        }
    }
}
