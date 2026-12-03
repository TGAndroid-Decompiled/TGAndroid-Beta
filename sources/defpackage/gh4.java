package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class gh4 implements pic {
    public final byte a;
    public final gi4 b;

    public gh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                gi4Var.finishFragment();
                return;
            case 1:
            case 3:
                gi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                gi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
