package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class k1c extends TLObject {
    public long id;
    public String md5_checksum;
    public String name;
    public int parts;

    public static k1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -181407105) {
            if (i != -95482955) {
                if (i != 1658620744) {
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
        return (k1c) TLObject.TLdeserialize("InputFile", tLObject, inputSerializedData, i, z);
    }
}
