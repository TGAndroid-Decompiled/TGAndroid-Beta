package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class e2c extends TLObject {
    public static e2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -352570692) {
            if (i != 1385335754) {
                if (i != 1713193015) {
                    tLObject = null;
                } else {
                    tLObject = new h2c();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (e2c) TLObject.TLdeserialize("ChatReactions", tLObject, inputSerializedData, i, z);
    }
}
