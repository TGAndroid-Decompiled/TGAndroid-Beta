package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class c1c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static c1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        d1c d1cVar;
        if (i != 448771445) {
            if (i != 1928391342) {
                d1cVar = null;
            } else {
                d1cVar = new d1c((byte) 1);
            }
        } else {
            d1cVar = new d1c((byte) 0);
        }
        return (c1c) TLObject.TLdeserialize("InputDocument", d1cVar, inputSerializedData, i, z);
    }
}
