package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class fn4 implements cxc {
    public final byte a;
    public final eo4 b;

    public fn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                eo4Var.finishFragment();
                return;
            case 1:
            case 3:
                eo4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                eo4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
