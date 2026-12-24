package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class exa extends wda {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !hh2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
