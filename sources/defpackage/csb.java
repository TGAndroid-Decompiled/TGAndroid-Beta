package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class csb extends TLObject {
    public static csb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -237467044) {
            if (i != 1011024320) {
                tLObject = null;
            } else {
                tLObject = new esb();
            }
        } else {
            tLObject = new TLObject();
        }
        return (csb) TLObject.TLdeserialize("AttachMenuBots", tLObject, inputSerializedData, i, z);
    }
}
