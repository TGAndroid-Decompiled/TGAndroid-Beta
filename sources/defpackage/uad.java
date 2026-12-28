package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class uad extends TLObject {
    public ArrayList<tub> chats = new ArrayList<>();
    public int count;

    public static uad a(InputSerializedData inputSerializedData, int i, boolean z) {
        uad uadVar;
        if (i != -1663561404) {
            if (i != 1694474197) {
                uadVar = null;
            } else {
                uadVar = new uad();
            }
        } else {
            uadVar = new uad();
        }
        return (uad) TLObject.TLdeserialize("messages.Chats", uadVar, inputSerializedData, i, z);
    }
}
