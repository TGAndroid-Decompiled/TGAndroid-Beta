package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lla extends u2a {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !se2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
