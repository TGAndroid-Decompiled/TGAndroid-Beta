package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class vac extends TLObject {
    public int flags;
    public double h;
    public double radius;
    public double rotation;
    public double w;
    public double x;
    public double y;

    public static vac a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -808853502) {
            if (i != 64088654) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (vac) TLObject.TLdeserialize("MediaAreaCoordinates", tLObject, inputSerializedData, i, z);
    }
}
