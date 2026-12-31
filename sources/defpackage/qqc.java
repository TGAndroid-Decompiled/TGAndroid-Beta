package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qqc extends TLObject {
    public long tag_long_id;

    public static qqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1992950669:
                tLObject = new TLObject();
                break;
            case 455247544:
                tLObject = new TLObject();
                break;
            case 1379771627:
                tLObject = new TLObject();
                break;
            case 2046153753:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (qqc) TLObject.TLdeserialize("Reaction", tLObject, inputSerializedData, i, z);
    }
}
