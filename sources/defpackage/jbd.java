package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class jbd extends TLObject {
    public static jbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1155883043) {
            if (i != 1508266805) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.params = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (jbd) TLObject.TLdeserialize("messages.EmojiGameInfo", tLObject, inputSerializedData, i, z);
    }
}
