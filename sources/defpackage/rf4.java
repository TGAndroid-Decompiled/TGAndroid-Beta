package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class rf4 implements rfc {
    public final byte a;
    public final rg4 b;

    public rf4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                rg4Var.finishFragment();
                return;
            case 1:
            case 3:
                rg4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                rg4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
