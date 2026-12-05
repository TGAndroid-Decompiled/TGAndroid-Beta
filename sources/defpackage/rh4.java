package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class rh4 implements fkc {
    public final byte a;
    public final ri4 b;

    public rh4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ri4Var.finishFragment();
                return;
            case 1:
            case 3:
                ri4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                ri4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
