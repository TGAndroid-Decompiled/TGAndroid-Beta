package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class k3c extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static k3c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1297942941:
                tLObject = new TLObject();
                break;
            case 43446532:
                tLObject = new TLObject();
                break;
            case 286776671:
                tLObject = new TLObject();
                break;
            case 541710092:
                tLObject = new TLRPC.TL_geoPoint_layer81();
                break;
            default:
                tLObject = null;
                break;
        }
        return (k3c) TLObject.TLdeserialize("GeoPoint", tLObject, inputSerializedData, i, z);
    }
}
