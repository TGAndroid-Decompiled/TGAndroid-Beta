package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class a2c extends TLObject {
    public static a2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1078612597) {
            if (i != 547062491) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (a2c) TLObject.TLdeserialize("ChannelLocation", tLObject, inputSerializedData, i, z);
    }
}
