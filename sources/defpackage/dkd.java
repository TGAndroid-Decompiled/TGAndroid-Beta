package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class dkd extends TLObject {
    public static dkd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 16313608) {
            if (i != 732034510) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.colors = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (dkd) TLObject.TLdeserialize("help.PeerColors", tLObject, inputSerializedData, i, z);
    }
}
