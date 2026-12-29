package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lqc extends TLObject {
    public static lqc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1997373508:
                tLObject = new TLObject();
                break;
            case -1884362354:
                tLObject = new TLRPC.TL_sendMessageUploadDocumentAction_old();
                break;
            case -1845219337:
                tLObject = new TLRPC.TL_sendMessageUploadVideoAction_old();
                break;
            case -1727382502:
                tLObject = new TLRPC.TL_sendMessageUploadPhotoAction_old();
                break;
            case -1584933265:
                tLObject = new TLObject();
                break;
            case -1441998364:
                tLObject = new TLObject();
                break;
            case -1336228175:
                tLObject = new TLObject();
                break;
            case -1234857938:
                tLObject = new TLObject();
                break;
            case -1150187996:
                tLObject = new TLRPC.TL_sendMessageUploadRoundAction_layer66();
                break;
            case -774682074:
                tLObject = new TLObject();
                break;
            case -718310409:
                tLObject = new TLObject();
                break;
            case -651419003:
                tLObject = new TLObject();
                break;
            case -606432698:
                tLObject = new TLObject();
                break;
            case -580219064:
                tLObject = new TLObject();
                break;
            case -424899985:
                tLObject = new TLRPC.TL_sendMessageUploadAudioAction_old();
                break;
            case -378127636:
                tLObject = new TLObject();
                break;
            case -212740181:
                tLObject = new TLObject();
                break;
            case -67566928:
                tLObject = new TLObject();
                break;
            case -44119819:
                tLObject = new TLObject();
                break;
            case 381645902:
                tLObject = new TLObject();
                break;
            case 393186209:
                tLObject = new TLObject();
                break;
            case 608050278:
                tLObject = new TLObject();
                break;
            case 630664139:
                tLObject = new TLObject();
                break;
            case 909162586:
                tLObject = new TLObject();
                break;
            case 1381386387:
                tLObject = new TLObject();
                break;
            case 1653390447:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (lqc) TLObject.TLdeserialize("SendMessageAction", tLObject, inputSerializedData, i, z);
    }
}
