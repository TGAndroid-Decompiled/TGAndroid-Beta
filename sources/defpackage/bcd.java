package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class bcd extends TLObject {
    public static bcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1963942446) {
            if (i != 223655517) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.sets = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (bcd) TLObject.TLdeserialize("messages.FoundStickerSets", tLObject, inputSerializedData, i, z);
    }
}
