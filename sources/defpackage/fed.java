package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class fed extends TLObject {
    public long hash;
    public ArrayList<rwb> statuses = new ArrayList<>();

    public static fed a(InputSerializedData inputSerializedData, int i, boolean z) {
        fed fedVar;
        if (i != -1866176559) {
            if (i != -796072379) {
                fedVar = null;
            } else {
                fedVar = new fed();
            }
        } else {
            fedVar = new fed();
        }
        return (fed) TLObject.TLdeserialize("account.EmojiStatuses", fedVar, inputSerializedData, i, z);
    }
}
