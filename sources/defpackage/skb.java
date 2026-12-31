package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class skb extends TLObject {
    public static skb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -237467044) {
            if (i != 1011024320) {
                tLObject = null;
            } else {
                tLObject = new ukb();
            }
        } else {
            tLObject = new TLObject();
        }
        return (skb) TLObject.TLdeserialize("AttachMenuBots", tLObject, inputSerializedData, i, z);
    }
}
