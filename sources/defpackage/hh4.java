package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class hh4 implements qic {
    public final byte a;
    public final hi4 b;

    public hh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                hi4Var.finishFragment();
                return;
            case 1:
            case 3:
                hi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                hi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
