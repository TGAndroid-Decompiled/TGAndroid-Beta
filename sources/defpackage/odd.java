package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class odd extends TLObject {
    public ArrayList<bxb> chats = new ArrayList<>();
    public int count;

    public static odd a(InputSerializedData inputSerializedData, int i, boolean z) {
        odd oddVar;
        if (i != -1663561404) {
            if (i != 1694474197) {
                oddVar = null;
            } else {
                oddVar = new odd();
            }
        } else {
            oddVar = new odd();
        }
        return (odd) TLObject.TLdeserialize("messages.Chats", oddVar, inputSerializedData, i, z);
    }
}
