package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class f5d extends TLObject {
    public ArrayList<qzc> users = new ArrayList<>();

    public static f5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject f5dVar;
        if (i != -1040948989) {
            if (i != 1822232318) {
                f5dVar = null;
            } else {
                f5dVar = new g5d();
            }
        } else {
            f5dVar = new f5d();
        }
        return (f5d) TLObject.TLdeserialize("aicompose.Tones", f5dVar, inputSerializedData, i, z);
    }
}
