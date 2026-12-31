package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public abstract class etc extends TLObject {
    public int can_craft_at;
    public int can_export_at;
    public int can_resell_at;
    public int can_transfer_at;
    public boolean can_upgrade;
    public ArrayList<Integer> collection_id = new ArrayList<>();
    public long convert_stars;
    public int date;
    public long drop_original_details_stars;
    public int flags;
    public bnc from_id;
    public fwc gift;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public int msg_id;
    public boolean name_hidden;
    public boolean pinned_to_top;
    public String prepaid_upgrade_hash;
    public boolean refunded;
    public long saved_id;
    public long transfer_stars;
    public boolean unsaved;
    public boolean upgrade_separate;
    public long upgrade_stars;

    public static etc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject etcVar;
        switch (i) {
            case -1987861422:
                etcVar = new etc();
                break;
            case -539360103:
                etcVar = new etc();
                break;
            case -355041186:
                etcVar = new etc();
                break;
            case 430552434:
                etcVar = new etc();
                break;
            case 514213599:
                etcVar = new etc();
                break;
            case 949728281:
                etcVar = new TL_stars.TL_savedStarGift_layer221_2();
                break;
            case 1105150972:
                etcVar = new etc();
                break;
            case 1616305061:
                etcVar = new etc();
                break;
            default:
                etcVar = null;
                break;
        }
        return (etc) TLObject.TLdeserialize("SavedStarGift", etcVar, inputSerializedData, i, z);
    }
}
