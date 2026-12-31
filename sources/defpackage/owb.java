package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class owb extends TLObject {
    public static owb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1209970170) {
            if (i != 2048790993) {
                tLObject = null;
            } else {
                tLObject = new pwb();
            }
        } else {
            tLObject = new TLObject();
        }
        return (owb) TLObject.TLdeserialize("EmojiList", tLObject, inputSerializedData, i, z);
    }
}
