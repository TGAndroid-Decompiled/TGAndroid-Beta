package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class s3c extends TLObject {
    public int date;
    public boolean from_admin;
    public ukc from_id;
    public int id;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    public static s3c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_groupCallMessage_layer216;
        if (i != -1870862194) {
            if (i != 445316222) {
                tL_groupCallMessage_layer216 = null;
            } else {
                tL_groupCallMessage_layer216 = new TLObject();
            }
        } else {
            tL_groupCallMessage_layer216 = new TLRPC.TL_groupCallMessage_layer216();
        }
        return (s3c) TLObject.TLdeserialize("GroupCallMessage", tL_groupCallMessage_layer216, inputSerializedData, i, z);
    }
}
