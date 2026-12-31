package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class sld extends TLObject {
    public static sld a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1146512295) {
            if (i != 1640638931) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.users = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (sld) TLObject.TLdeserialize("messages.ChatInviteJoinResult", tLObject, inputSerializedData, i, z);
    }
}
