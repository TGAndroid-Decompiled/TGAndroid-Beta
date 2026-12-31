package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rsb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<ksb> participants = new ArrayList<>();
    public ksb self_participant;
    public int version;

    public static rsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject rsbVar;
        switch (i) {
            case -2023500831:
                rsbVar = new rsb();
                break;
            case -57668565:
                rsbVar = new usb((byte) 0);
                break;
            case 265468810:
                rsbVar = new usb((byte) 1);
                break;
            case 1018991608:
                rsbVar = new rsb();
                break;
            case 1061556205:
                rsbVar = new rsb();
                break;
            case 2017571861:
                rsbVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                rsbVar = null;
                break;
        }
        return (rsb) TLObject.TLdeserialize("ChatParticipants", rsbVar, inputSerializedData, i, z);
    }
}
