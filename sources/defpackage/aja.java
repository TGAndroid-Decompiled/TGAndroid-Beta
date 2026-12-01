package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aja extends i0a {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !ae2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
