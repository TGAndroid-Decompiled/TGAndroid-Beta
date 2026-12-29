package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class hbd extends TLObject {
    public static hbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1000708810) {
            if (i != -860107216) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.entities = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (hbd) TLObject.TLdeserialize("help.AppUpdate", tLObject, inputSerializedData, i, z);
    }
}
