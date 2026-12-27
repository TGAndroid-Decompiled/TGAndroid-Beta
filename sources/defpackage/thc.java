package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class thc extends TLObject {
    public static thc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1707242387) {
            if (i != -199313886) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.themes = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (thc) TLObject.TLdeserialize("account.Themes", tLObject, inputSerializedData, i, z);
    }
}
