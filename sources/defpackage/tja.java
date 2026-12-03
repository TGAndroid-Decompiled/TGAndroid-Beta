package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tja extends b1a {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !ne2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
