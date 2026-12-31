package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class t9d extends TLObject {
    public boolean by_me;
    public int expires;

    public static t9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_userStatusHidden;
        switch (i) {
            case -813865807:
                tL_userStatusHidden = new TLRPC.TL_userStatusHidden();
                break;
            case -496024847:
                tL_userStatusHidden = new TLObject();
                break;
            case -306628279:
                tL_userStatusHidden = new TLObject();
                break;
            case 9203775:
                tL_userStatusHidden = new TLObject();
                break;
            case 129960444:
                tL_userStatusHidden = new TLObject();
                break;
            case 164646985:
                tL_userStatusHidden = new TLObject();
                break;
            case 1410997530:
                tL_userStatusHidden = new TLObject();
                break;
            case 1703516023:
                tL_userStatusHidden = new TLObject();
                break;
            case 2011940674:
                tL_userStatusHidden = new TLObject();
                break;
            case 2065268168:
                tL_userStatusHidden = new TLObject();
                break;
            default:
                tL_userStatusHidden = null;
                break;
        }
        return (t9d) TLObject.TLdeserialize("UserStatus", tL_userStatusHidden, inputSerializedData, i, z);
    }
}
