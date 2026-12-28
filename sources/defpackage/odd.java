package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class odd extends TLObject {
    public long hash;

    public static odd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2003084817) {
            if (i != 844731658) {
                tLObject = null;
            } else {
                tLObject = new pdd();
            }
        } else {
            tLObject = new TLObject();
        }
        return (odd) TLObject.TLdeserialize("messages.SavedReactionTags", tLObject, inputSerializedData, i, z);
    }
}
