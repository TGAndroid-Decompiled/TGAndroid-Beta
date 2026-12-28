package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class f7c extends TLObject {
    public static f7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -251549057) {
            if (i != 545636920) {
                if (i != 1764202389) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (f7c) TLObject.TLdeserialize("InputSavedStarGift", tLObject, inputSerializedData, i, z);
    }
}
