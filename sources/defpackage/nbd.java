package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class nbd extends TLObject {
    public static nbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2011186869) {
            if (i != 1874111879) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.groups = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (nbd) TLObject.TLdeserialize("messages.EmojiGroups", tLObject, inputSerializedData, i, z);
    }
}
