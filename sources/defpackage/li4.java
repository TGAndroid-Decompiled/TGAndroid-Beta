package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class li4 implements cqc {
    public final byte a;
    public final kj4 b;

    public li4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                kj4Var.finishFragment();
                return;
            case 1:
            case 3:
                kj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                kj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
