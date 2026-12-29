package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ked extends TLObject {
    public static ked a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 410107472) {
            if (i != 572915951) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.users = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            ?? tLObject3 = new TLObject();
            tLObject3.users = new ArrayList<>();
            tLObject = tLObject3;
        }
        return (ked) TLObject.TLdeserialize("messages.ExportedChatInvite", tLObject, inputSerializedData, i, z);
    }
}
