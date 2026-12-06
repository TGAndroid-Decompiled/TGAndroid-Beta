package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class vh4 implements mkc {
    public final byte a;
    public final vi4 b;

    public vh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                vi4Var.finishFragment();
                return;
            case 1:
            case 3:
                vi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                vi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
