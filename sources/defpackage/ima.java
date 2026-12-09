package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ima extends p3a {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !we2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
