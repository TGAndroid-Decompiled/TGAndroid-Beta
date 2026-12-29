package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class sic extends TLObject {
    public static sic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2134272152:
                tLObject = new TLObject();
                break;
            case -1777752804:
                tLObject = new TLObject();
                break;
            case -1629621880:
                tLObject = new TLObject();
                break;
            case -1614803355:
                tLObject = new TLObject();
                break;
            case -1253451181:
                tLObject = new tic((byte) 6);
                break;
            case -1040652646:
                tLObject = new tic((byte) 4);
                break;
            case -648121413:
                tLObject = new TLRPC.TL_inputMessagesFilterPhotoVideoDocuments();
                break;
            case -530392189:
                tLObject = new tic((byte) 1);
                break;
            case -419271411:
                tLObject = new tic((byte) 3);
                break;
            case -97793782:
                tLObject = new TLObject();
                break;
            case -3644025:
                tLObject = new TLObject();
                break;
            case 464520273:
                tLObject = new tic((byte) 5);
                break;
            case 928101534:
                tLObject = new TLObject();
                break;
            case 975236280:
                tLObject = new tic((byte) 0);
                break;
            case 1358283666:
                tLObject = new tic((byte) 7);
                break;
            case 1458172132:
                tLObject = new TLObject();
                break;
            case 1474492012:
                tLObject = new tic((byte) 2);
                break;
            case 2054952868:
                tLObject = new TLObject();
                break;
            case 2129714567:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (sic) TLObject.TLdeserialize("MessagesFilter", tLObject, inputSerializedData, i, z);
    }
}
