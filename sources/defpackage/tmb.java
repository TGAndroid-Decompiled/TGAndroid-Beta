package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class tmb extends TLObject {
    public static tmb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -944407322) {
            if (i != 1113113093) {
                if (i != 1966318984) {
                    tLObject = null;
                } else {
                    tLObject = new vmb((byte) 1);
                }
            } else {
                tLObject = new vmb((byte) 0);
            }
        } else {
            tLObject = new TLObject();
        }
        return (tmb) TLObject.TLdeserialize("BotMenuButton", tLObject, inputSerializedData, i, z);
    }
}
