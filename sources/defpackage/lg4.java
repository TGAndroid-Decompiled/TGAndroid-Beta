package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class lg4 implements vhc {
    public final byte a;
    public final lh4 b;

    public lg4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                lh4Var.finishFragment();
                return;
            case 1:
            case 3:
                lh4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                lh4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
