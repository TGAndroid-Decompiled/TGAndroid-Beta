package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class qfc extends TLObject {
    public boolean can_see_list;
    public int flags;
    public boolean min;
    public boolean reactions_as_tags;
    public ArrayList<TLRPC.ReactionCount> results = new ArrayList<>();
    public ArrayList<kfc> recent_reactions = new ArrayList<>();
    public ArrayList<tfc> top_reactors = new ArrayList<>();

    public static qfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageReactions_layer137;
        switch (i) {
            case -1199954735:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactions_layer137();
                break;
            case 142306870:
                tL_messageReactions_layer137 = new TLRPC.TL_messageReactionsOld();
                break;
            case 171155211:
                tL_messageReactions_layer137 = new qfc();
                break;
            case 1328256121:
                tL_messageReactions_layer137 = new qfc();
                break;
            default:
                tL_messageReactions_layer137 = null;
                break;
        }
        return (qfc) TLObject.TLdeserialize("MessageReactions", tL_messageReactions_layer137, inputSerializedData, i, z);
    }
}
