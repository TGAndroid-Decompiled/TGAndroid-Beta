package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class kod extends TLObject {
    public static kod a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1071681560) {
            if (i != -130358751) {
                if (i != 1153080793) {
                    tLObject = null;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.dialogs = new ArrayList<>();
                    tLObject2.messages = new ArrayList<>();
                    tLObject2.chats = new ArrayList<>();
                    tLObject2.users = new ArrayList<>();
                    tLObject = tLObject2;
                }
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.dialogs = new ArrayList<>();
                tLObject3.messages = new ArrayList<>();
                tLObject3.chats = new ArrayList<>();
                tLObject3.users = new ArrayList<>();
                tLObject = tLObject3;
            }
        } else {
            tLObject = new TLObject();
        }
        return (kod) TLObject.TLdeserialize("messages.SavedDialogs", tLObject, inputSerializedData, i, z);
    }
}
