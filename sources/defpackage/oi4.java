package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class oi4 implements zmc {
    public final byte a;
    public final nj4 b;

    public oi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                nj4Var.finishFragment();
                return;
            case 1:
            case 3:
                nj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                nj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
