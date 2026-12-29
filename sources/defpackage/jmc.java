package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class jmc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public TLRPC.MessageMedia solution_media;
    public int total_voters;
    public ArrayList<hmc> results = new ArrayList<>();
    public ArrayList<ukc> recent_voters = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> solution_entities = new ArrayList<>();

    public static jmc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jmcVar;
        switch (i) {
            case -1166298786:
                jmcVar = new jmc();
                break;
            case -1159937629:
                jmcVar = new TLRPC.TL_pollResults_layer131();
                break;
            case -932174686:
                jmcVar = new TLRPC.TL_pollResults_layer111();
                break;
            case -591909213:
                jmcVar = new TLRPC.TL_pollResults_layer158();
                break;
            case 1465219162:
                jmcVar = new jmc();
                break;
            case 2061444128:
                jmcVar = new jmc();
                break;
            default:
                jmcVar = null;
                break;
        }
        return (jmc) TLObject.TLdeserialize("PollResults", jmcVar, inputSerializedData, i, z);
    }
}
