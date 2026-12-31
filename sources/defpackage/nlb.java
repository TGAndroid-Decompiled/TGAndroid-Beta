package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class nlb extends TLObject {
    public String command;
    public String description;
    public boolean ephemeral;

    public static nlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1739401518) {
            if (i != -1032140601) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (nlb) TLObject.TLdeserialize("BotCommand", tLObject, inputSerializedData, i, z);
    }
}
