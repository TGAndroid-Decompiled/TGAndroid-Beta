package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class tyb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<TLRPC.ChatParticipant> participants = new ArrayList<>();
    public TLRPC.ChatParticipant self_participant;
    public int version;

    public static tyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tybVar;
        switch (i) {
            case -2023500831:
                tybVar = new tyb();
                break;
            case -57668565:
                tybVar = new tyb();
                break;
            case 265468810:
                tybVar = new TLRPC.TL_chatParticipantsForbidden_old();
                break;
            case 1018991608:
                tybVar = new tyb();
                break;
            case 1061556205:
                tybVar = new tyb();
                break;
            case 2017571861:
                tybVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                tybVar = null;
                break;
        }
        return (tyb) TLObject.TLdeserialize("ChatParticipants", tybVar, inputSerializedData, i, z);
    }
}
