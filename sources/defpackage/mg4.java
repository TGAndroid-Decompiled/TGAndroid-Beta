package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class mg4 implements shc {
    public final byte a;
    public final mh4 b;

    public mg4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                mh4Var.finishFragment();
                return;
            case 1:
            case 3:
                mh4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                mh4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
