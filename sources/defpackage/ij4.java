package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class ij4 implements d8f {
    public final byte a;
    public final hk4 b;

    public ij4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                hk4Var.finishFragment();
                return;
            case 1:
            case 3:
                hk4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                hk4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
