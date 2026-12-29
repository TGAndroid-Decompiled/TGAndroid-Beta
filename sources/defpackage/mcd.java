package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class mcd extends TLObject {
    public int hash;
    public ArrayList<dvc> timezones = new ArrayList<>();

    public static mcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        mcd mcdVar;
        if (i != -1761146676) {
            if (i != 2071260529) {
                mcdVar = null;
            } else {
                mcdVar = new mcd();
            }
        } else {
            mcdVar = new mcd();
        }
        return (mcd) TLObject.TLdeserialize("help.TimezonesList", mcdVar, inputSerializedData, i, z);
    }
}
