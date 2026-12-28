package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class s9d extends TLObject {
    public int hash;
    public ArrayList<ksc> timezones = new ArrayList<>();

    public static s9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        s9d s9dVar;
        if (i != -1761146676) {
            if (i != 2071260529) {
                s9dVar = null;
            } else {
                s9dVar = new s9d();
            }
        } else {
            s9dVar = new s9d();
        }
        return (s9d) TLObject.TLdeserialize("help.TimezonesList", s9dVar, inputSerializedData, i, z);
    }
}
