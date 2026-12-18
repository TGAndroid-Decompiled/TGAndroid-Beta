package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class dm4 implements yvc {
    public final byte a;
    public final bn4 b;

    public dm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bn4Var.finishFragment();
                return;
            case 1:
            case 3:
                bn4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                bn4Var.y0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
