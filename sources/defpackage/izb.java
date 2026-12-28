package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class izb extends TLObject {
    public static izb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1209970170) {
            if (i != 2048790993) {
                tLObject = null;
            } else {
                tLObject = new jzb();
            }
        } else {
            tLObject = new TLObject();
        }
        return (izb) TLObject.TLdeserialize("EmojiList", tLObject, inputSerializedData, i, z);
    }
}
