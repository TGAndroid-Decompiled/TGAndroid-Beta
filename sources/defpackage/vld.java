package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class vld extends TLObject {
    public ArrayList<iqb> chats = new ArrayList<>();
    public int count;

    public static vld a(InputSerializedData inputSerializedData, int i, boolean z) {
        vld vldVar;
        if (i != -1663561404) {
            if (i != 1694474197) {
                vldVar = null;
            } else {
                vldVar = new vld();
            }
        } else {
            vldVar = new vld();
        }
        return (vld) TLObject.TLdeserialize("messages.Chats", vldVar, inputSerializedData, i, z);
    }
}
