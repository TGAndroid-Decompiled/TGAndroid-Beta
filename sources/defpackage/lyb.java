package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class lyb extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static lyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1297942941:
                tLObject = new TLObject();
                break;
            case 43446532:
                tLObject = new pyb((byte) 0);
                break;
            case 286776671:
                tLObject = new TLObject();
                break;
            case 541710092:
                tLObject = new pyb((byte) 1);
                break;
            default:
                tLObject = null;
                break;
        }
        return (lyb) TLObject.TLdeserialize("GeoPoint", tLObject, inputSerializedData, i, z);
    }
}
