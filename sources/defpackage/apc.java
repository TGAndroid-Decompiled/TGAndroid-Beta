package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class apc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public mfc solution_media;
    public int total_voters;
    public ArrayList<uoc> results = new ArrayList<>();
    public ArrayList<bnc> recent_voters = new ArrayList<>();
    public ArrayList<fec> solution_entities = new ArrayList<>();

    public static apc a(InputSerializedData inputSerializedData, int i, boolean z) {
        apc apcVar;
        switch (i) {
            case -1166298786:
                apcVar = new apc();
                break;
            case -1159937629:
                apcVar = new apc();
                break;
            case -932174686:
                apcVar = new apc();
                break;
            case -591909213:
                apcVar = new apc();
                break;
            case 1465219162:
                apcVar = new apc();
                break;
            case 2061444128:
                apcVar = new apc();
                break;
            default:
                apcVar = null;
                break;
        }
        return (apc) TLObject.TLdeserialize("PollResults", apcVar, inputSerializedData, i, z);
    }
}
