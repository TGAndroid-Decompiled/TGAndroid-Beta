package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class h4c extends TLObject {
    public long access_hash;
    public long id;
    public int msg_id;
    public String slug;

    public static h4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1945083841) {
            if (i != -659913713) {
                if (i != -33127873) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (h4c) TLObject.TLdeserialize("InputGroupCall", tLObject, inputSerializedData, i, z);
    }
}
