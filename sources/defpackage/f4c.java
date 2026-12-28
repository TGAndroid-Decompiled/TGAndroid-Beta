package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class f4c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static f4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        g4c g4cVar;
        if (i != -457104426) {
            if (i != 1210199983) {
                g4cVar = null;
            } else {
                g4cVar = new g4c((byte) 0);
            }
        } else {
            g4cVar = new g4c((byte) 1);
        }
        return (f4c) TLObject.TLdeserialize("InputGeoPoint", g4cVar, inputSerializedData, i, z);
    }
}
