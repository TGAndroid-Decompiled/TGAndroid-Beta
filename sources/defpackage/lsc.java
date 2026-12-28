package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lsc extends TLObject {
    public cic completed_by;
    public int date;
    public int id;

    public static lsc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (lsc) TLObject.TLdeserialize("TodoCompletion", tLObject, inputSerializedData, i, z);
    }
}
