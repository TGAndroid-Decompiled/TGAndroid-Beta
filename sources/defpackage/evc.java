package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class evc extends TLObject {
    public ukc completed_by;
    public int date;
    public int id;

    public static evc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 572241380) {
            if (i != 1287725239) {
                tLObject = null;
            } else {
                tLObject = new TLRPC.TL_todoCompletion_layer216();
            }
        } else {
            tLObject = new TLObject();
        }
        return (evc) TLObject.TLdeserialize("TodoCompletion", tLObject, inputSerializedData, i, z);
    }
}
