package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class d6d extends TLObject {
    public long hash;
    public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

    public static d6d a(InputSerializedData inputSerializedData, int i, boolean z) {
        d6d d6dVar;
        if (i != -1866176559) {
            if (i != -796072379) {
                d6dVar = null;
            } else {
                d6dVar = new d6d();
            }
        } else {
            d6dVar = new d6d();
        }
        return (d6d) TLObject.TLdeserialize("account.EmojiStatuses", d6dVar, inputSerializedData, i, z);
    }
}
