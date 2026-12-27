package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class glc extends TLObject {
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public int count;

    public static glc a(InputSerializedData inputSerializedData, int i, boolean z) {
        glc glcVar;
        if (i != -1663561404) {
            if (i != 1694474197) {
                glcVar = null;
            } else {
                glcVar = new glc();
            }
        } else {
            glcVar = new glc();
        }
        return (glc) TLObject.TLdeserialize("messages.Chats", glcVar, inputSerializedData, i, z);
    }
}
