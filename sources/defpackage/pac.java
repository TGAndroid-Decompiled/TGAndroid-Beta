package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class pac extends TLObject {
    public String few_value;
    public String key;
    public String many_value;
    public String one_value;
    public String other_value;
    public String two_value;
    public String value;
    public String zero_value;

    public static pac a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -892239370) {
            if (i != 695856818) {
                if (i != 1816636575) {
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
        return (pac) TLObject.TLdeserialize("LangPackString", tLObject, inputSerializedData, i, z);
    }
}
