package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rwb extends TLObject {
    public int until;

    public static rwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1835310691:
                tLObject = new TLObject();
                break;
            case -402717046:
                tLObject = new TLObject();
                break;
            case -97474361:
                tLObject = new TLRPC.TL_emojiStatusUntil_layer197();
                break;
            case 118758847:
                tLObject = new TLObject();
                break;
            case 769727150:
                tLObject = new TLObject();
                break;
            case 1904500795:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (rwb) TLObject.TLdeserialize("EmojiStatus", tLObject, inputSerializedData, i, z);
    }
}
