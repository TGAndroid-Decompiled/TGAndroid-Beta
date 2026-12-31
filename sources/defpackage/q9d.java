package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class q9d extends TLObject {
    public int dc_id;
    public int flags;
    public boolean has_video;
    public boolean personal;
    public TLRPC.FileLocation photo_big;
    public long photo_id;
    public TLRPC.FileLocation photo_small;
    public BitmapDrawable strippedBitmap;
    public byte[] stripped_thumb;

    public static q9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2100168954:
                tLObject = new TLObject();
                break;
            case -1727196013:
                tLObject = new TLRPC.TL_userProfilePhoto_old();
                break;
            case -865771401:
                tLObject = new TLRPC.TL_userProfilePhoto_layer127();
                break;
            case -715532088:
                tLObject = new TLRPC.TL_userProfilePhoto_layer97();
                break;
            case -321430132:
                tLObject = new TLRPC.TL_userProfilePhoto_layer115();
                break;
            case 1326562017:
                tLObject = new TLObject();
                break;
            case 1775479590:
                tLObject = new TLRPC.TL_userProfilePhoto_layer126();
                break;
            default:
                tLObject = null;
                break;
        }
        return (q9d) TLObject.TLdeserialize("UserProfilePhoto", tLObject, inputSerializedData, i, z);
    }
}
