package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class hn4 implements kyc {
    public final byte a;
    public final go4 b;

    public hn4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                go4Var.finishFragment();
                return;
            case 1:
            case 3:
                go4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                go4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
