package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class ni4 implements xmc {
    public final byte a;
    public final mj4 b;

    public ni4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                mj4Var.finishFragment();
                return;
            case 1:
            case 3:
                mj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                mj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
