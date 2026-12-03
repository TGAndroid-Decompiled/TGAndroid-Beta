package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uja extends c1a {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !oe2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
