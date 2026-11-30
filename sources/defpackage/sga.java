package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sga extends cy9 {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !fd2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
