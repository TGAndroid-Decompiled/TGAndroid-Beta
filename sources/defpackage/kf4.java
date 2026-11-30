package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class kf4 implements gfc {
    public final byte a;
    public final kg4 b;

    public kf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                kg4Var.finishFragment();
                return;
            case 1:
            case 3:
                kg4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                kg4Var.p0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
