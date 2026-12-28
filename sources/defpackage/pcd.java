package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class pcd extends TLObject {
    public ArrayList<TLRPC.Document> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public lmc search_flood;
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static pcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        pcd pcdVar;
        switch (i) {
            case -1938715001:
                pcdVar = new TLRPC.TL_messages_messages_layer215();
                break;
            case -948520370:
                ?? pcdVar2 = new pcd();
                pcdVar2.topics = new ArrayList<>();
                pcdVar = pcdVar2;
                break;
            case 494135274:
                pcdVar = new rcd();
                break;
            case 978610270:
                pcdVar = new TLRPC.TL_messages_messagesSlice_layer210();
                break;
            case 1595959062:
                pcdVar = new tcd();
                break;
            case 1951620897:
                pcdVar = new pcd();
                break;
            case 1982539325:
                pcdVar = new TLRPC.TL_messages_messagesSlice_layer215();
                break;
            default:
                pcdVar = null;
                break;
        }
        return (pcd) TLObject.TLdeserialize("messages.Messages", pcdVar, inputSerializedData, i, z);
    }
}
