package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class qf4 implements ngc {
    public final byte a;
    public final qg4 b;

    public qf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                qg4Var.finishFragment();
                return;
            case 1:
            case 3:
                qg4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                qg4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
