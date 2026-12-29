package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class roc extends TLObject {
    public ukc peer;
    public boolean pinned;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int top_message;
    public int unread_count;
    public int unread_reactions_count;

    public static roc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1115174036) {
            if (i != 1681948327) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (roc) TLObject.TLdeserialize("SavedDialog", tLObject, inputSerializedData, i, z);
    }
}
