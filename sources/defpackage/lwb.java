package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lwb extends TLObject {
    public long admin_id;
    public long chat_id;
    public ArrayList<TLRPC.ChatParticipant> participants = new ArrayList<>();
    public TLRPC.ChatParticipant self_participant;
    public int version;

    public static lwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lwbVar;
        switch (i) {
            case -2023500831:
                lwbVar = new lwb();
                break;
            case -57668565:
                lwbVar = new lwb();
                break;
            case 265468810:
                lwbVar = new TLRPC.TL_chatParticipantsForbidden_old();
                break;
            case 1018991608:
                lwbVar = new lwb();
                break;
            case 1061556205:
                lwbVar = new lwb();
                break;
            case 2017571861:
                lwbVar = new TLRPC.TL_chatParticipants_old();
                break;
            default:
                lwbVar = null;
                break;
        }
        return (lwb) TLObject.TLdeserialize("ChatParticipants", lwbVar, inputSerializedData, i, z);
    }
}
