package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class v8c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static v8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        w8c w8cVar;
        if (i != 483901197) {
            if (i != 1001634122) {
                w8cVar = null;
            } else {
                w8cVar = new w8c((byte) 0);
            }
        } else {
            w8cVar = new w8c((byte) 1);
        }
        return (v8c) TLObject.TLdeserialize("InputPhoto", w8cVar, inputSerializedData, i, z);
    }
}
