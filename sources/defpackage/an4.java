package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class an4 implements qhe {
    public final byte a;
    public final zn4 b;

    public an4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                zn4Var.finishFragment();
                return;
            case 1:
            case 3:
                zn4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                zn4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
