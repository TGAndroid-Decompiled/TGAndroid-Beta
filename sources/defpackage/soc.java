package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class soc extends TLObject {
    public int close_date;
    public int close_period;
    public boolean closed;
    public boolean creator;
    public int flags;
    public long hash;
    public boolean hide_results_until_close;
    public long id;
    public boolean multiple_choice;
    public boolean open_answers;
    public boolean public_voters;
    public boolean quiz;
    public boolean revoting_disabled;
    public boolean shuffle_answers;
    public ArrayList<toc> shuffled_answers;
    public boolean subscribers_only;
    public TLRPC.TL_textWithEntities question = new TLRPC.TL_textWithEntities();
    public ArrayList<toc> answers = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();

    public static soc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        soc socVar;
        switch (i) {
            case -2032041631:
                socVar = new soc();
                socVar.hash = 0L;
                break;
            case -1771164225:
                socVar = new soc();
                break;
            case -1351325818:
                socVar = new TLRPC.TL_poll_toDelete();
                break;
            case -1203610647:
                socVar = new soc();
                break;
            case -716006138:
                socVar = new soc();
                socVar.hash = 0L;
                break;
            case 1484026161:
                socVar = new TLRPC.TL_poll_layer223();
                break;
            default:
                socVar = null;
                break;
        }
        return (soc) TLObject.TLdeserialize("Poll", socVar, inputSerializedData, i, z);
    }
}
