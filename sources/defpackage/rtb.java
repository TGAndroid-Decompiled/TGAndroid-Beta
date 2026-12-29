package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class rtb extends TLObject {
    public static rtb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -944407322) {
            if (i != 1113113093) {
                if (i != 1966318984) {
                    tLObject = null;
                } else {
                    tLObject = new ttb((byte) 1);
                }
            } else {
                tLObject = new ttb((byte) 0);
            }
        } else {
            tLObject = new TLObject();
        }
        return (rtb) TLObject.TLdeserialize("BotMenuButton", tLObject, inputSerializedData, i, z);
    }
}
