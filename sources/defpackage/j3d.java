package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class j3d extends TLObject {
    public long hash;
    public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

    public static j3d a(InputSerializedData inputSerializedData, int i, boolean z) {
        j3d j3dVar;
        if (i != -1866176559) {
            if (i != -796072379) {
                j3dVar = null;
            } else {
                j3dVar = new j3d();
            }
        } else {
            j3dVar = new j3d();
        }
        return (j3d) TLObject.TLdeserialize("account.EmojiStatuses", j3dVar, inputSerializedData, i, z);
    }
}
