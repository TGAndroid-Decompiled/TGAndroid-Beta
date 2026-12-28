package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class jrb extends TLObject {
    public static jrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -944407322) {
            if (i != 1113113093) {
                if (i != 1966318984) {
                    tLObject = null;
                } else {
                    tLObject = new lrb((byte) 1);
                }
            } else {
                tLObject = new lrb((byte) 0);
            }
        } else {
            tLObject = new TLObject();
        }
        return (jrb) TLObject.TLdeserialize("BotMenuButton", tLObject, inputSerializedData, i, z);
    }
}
