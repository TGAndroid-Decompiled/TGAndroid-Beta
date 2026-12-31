package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class r9c extends TLObject {
    public s9c coordinates;
    public boolean dark;
    public boolean flipped;
    public qqc reaction;

    public static r9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1300094593:
                tLObject = new TLObject();
                break;
            case -1098720356:
                tLObject = new TLObject();
                break;
            case -891992787:
                tLObject = new TLObject();
                break;
            case -544523486:
                tLObject = new TLObject();
                break;
            case 340088945:
                tLObject = new TLObject();
                break;
            case 577893055:
                tLObject = new TLObject();
                break;
            case 926421125:
                tLObject = new TLObject();
                break;
            case 1235637404:
                tLObject = new TLObject();
                break;
            case 1468491885:
                tLObject = new TLObject();
                break;
            case 1996756655:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (r9c) TLObject.TLdeserialize("MediaArea", tLObject, inputSerializedData, i, z);
    }
}
