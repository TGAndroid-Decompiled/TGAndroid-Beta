package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class pcc extends TLObject {
    public static pcc a(InputSerializedData inputSerializedData, int i, boolean z) {
        ucc uccVar;
        switch (i) {
            case -1715350371:
                uccVar = new ucc();
                break;
            case -1222740358:
                uccVar = new TLObject();
                break;
            case -952869270:
                uccVar = new TLObject();
                break;
            case -146520221:
                ?? tLObject = new TLObject();
                tLObject.value = new ArrayList<>();
                uccVar = tLObject;
                break;
            case 736157604:
                uccVar = new TLObject();
                break;
            case 1064139624:
                uccVar = new TLObject();
                break;
            default:
                uccVar = null;
                break;
        }
        return (pcc) TLObject.TLdeserialize("JSONValue", uccVar, inputSerializedData, i, z);
    }
}
