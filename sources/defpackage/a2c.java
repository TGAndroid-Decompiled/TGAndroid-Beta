package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class a2c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static a2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        b2c b2cVar;
        if (i != -457104426) {
            if (i != 1210199983) {
                b2cVar = null;
            } else {
                b2cVar = new b2c((byte) 0);
            }
        } else {
            b2cVar = new b2c((byte) 1);
        }
        return (a2c) TLObject.TLdeserialize("InputGeoPoint", b2cVar, inputSerializedData, i, z);
    }
}
