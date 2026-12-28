package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class e6c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static e6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        f6c f6cVar;
        if (i != 483901197) {
            if (i != 1001634122) {
                f6cVar = null;
            } else {
                f6cVar = new f6c((byte) 0);
            }
        } else {
            f6cVar = new f6c((byte) 1);
        }
        return (e6c) TLObject.TLdeserialize("InputPhoto", f6cVar, inputSerializedData, i, z);
    }
}
