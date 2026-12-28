package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class rjc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public TLRPC.MessageMedia solution_media;
    public int total_voters;
    public ArrayList<pjc> results = new ArrayList<>();
    public ArrayList<cic> recent_voters = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> solution_entities = new ArrayList<>();

    public static rjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject rjcVar;
        switch (i) {
            case -1166298786:
                rjcVar = new rjc();
                break;
            case -1159937629:
                rjcVar = new TLRPC.TL_pollResults_layer131();
                break;
            case -932174686:
                rjcVar = new TLRPC.TL_pollResults_layer111();
                break;
            case -591909213:
                rjcVar = new TLRPC.TL_pollResults_layer158();
                break;
            case 1465219162:
                rjcVar = new rjc();
                break;
            case 2061444128:
                rjcVar = new rjc();
                break;
            default:
                rjcVar = null;
                break;
        }
        return (rjc) TLObject.TLdeserialize("PollResults", rjcVar, inputSerializedData, i, z);
    }
}
