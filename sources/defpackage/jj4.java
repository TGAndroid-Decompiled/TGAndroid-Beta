package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class jj4 implements ubf {
    public final byte a;
    public final ik4 b;

    public jj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ik4Var.finishFragment();
                return;
            case 1:
            case 3:
                ik4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                ik4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
