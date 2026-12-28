package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class h3c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static h3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        i3c i3cVar;
        if (i != 448771445) {
            if (i != 1928391342) {
                i3cVar = null;
            } else {
                i3cVar = new i3c((byte) 1);
            }
        } else {
            i3cVar = new i3c((byte) 0);
        }
        return (h3c) TLObject.TLdeserialize("InputDocument", i3cVar, inputSerializedData, i, z);
    }
}
