package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class jlb extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;
    public String title;

    public static jlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1778593322) {
            if (i != 1571189943) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (jlb) TLObject.TLdeserialize("BotApp", tLObject, inputSerializedData, i, z);
    }
}
