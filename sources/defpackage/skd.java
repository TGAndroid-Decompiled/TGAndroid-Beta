package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class skd extends TLObject {
    public int hash;
    public ArrayList<l1d> timezones = new ArrayList<>();

    public static skd a(InputSerializedData inputSerializedData, int i, boolean z) {
        skd skdVar;
        if (i != -1761146676) {
            if (i != 2071260529) {
                skdVar = null;
            } else {
                skdVar = new skd();
            }
        } else {
            skdVar = new skd();
        }
        return (skd) TLObject.TLdeserialize("help.TimezonesList", skdVar, inputSerializedData, i, z);
    }
}
