package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rxb extends TLObject {
    public int expires;
    public int flags;
    public String token;
    public String url;

    public static rxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_exportedNoPaidMessagesToken_legacy;
        if (i != -1635682142) {
            if (i != -816773698) {
                if (i != 1767755842) {
                    tL_exportedNoPaidMessagesToken_legacy = null;
                } else {
                    tL_exportedNoPaidMessagesToken_legacy = new TLObject();
                }
            } else {
                tL_exportedNoPaidMessagesToken_legacy = new TLRPC.TL_exportedNoPaidMessagesToken_layer232();
            }
        } else {
            tL_exportedNoPaidMessagesToken_legacy = new TLRPC.TL_exportedNoPaidMessagesToken_legacy();
        }
        return (rxb) TLObject.TLdeserialize("ExportedNoPaidMessagesToken", tL_exportedNoPaidMessagesToken_legacy, inputSerializedData, i, z);
    }
}
