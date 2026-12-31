package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class u8c extends TLObject {
    public static u8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        z8c z8cVar;
        switch (i) {
            case -1715350371:
                z8cVar = new z8c();
                break;
            case -1222740358:
                z8cVar = new TLObject();
                break;
            case -952869270:
                z8cVar = new TLObject();
                break;
            case -146520221:
                ?? tLObject = new TLObject();
                tLObject.value = new ArrayList<>();
                z8cVar = tLObject;
                break;
            case 736157604:
                z8cVar = new TLObject();
                break;
            case 1064139624:
                z8cVar = new TLObject();
                break;
            default:
                z8cVar = null;
                break;
        }
        return (u8c) TLObject.TLdeserialize("JSONValue", z8cVar, inputSerializedData, i, z);
    }
}
