package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class upb extends TLObject {
    public static upb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -237467044) {
            if (i != 1011024320) {
                tLObject = null;
            } else {
                tLObject = new wpb();
            }
        } else {
            tLObject = new TLObject();
        }
        return (upb) TLObject.TLdeserialize("AttachMenuBots", tLObject, inputSerializedData, i, z);
    }
}
