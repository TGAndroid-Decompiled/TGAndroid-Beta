package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public abstract class voc extends TLObject {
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
    public ukc from_id;
    public TL_stars.StarGift gift;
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

    public static voc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vocVar;
        switch (i) {
            case -1987861422:
                vocVar = new voc();
                break;
            case -539360103:
                vocVar = new voc();
                break;
            case -355041186:
                vocVar = new voc();
                break;
            case 430552434:
                vocVar = new voc();
                break;
            case 514213599:
                vocVar = new voc();
                break;
            case 949728281:
                vocVar = new TL_stars.TL_savedStarGift_layer221_2();
                break;
            case 1105150972:
                vocVar = new voc();
                break;
            case 1616305061:
                vocVar = new voc();
                break;
            default:
                vocVar = null;
                break;
        }
        return (voc) TLObject.TLdeserialize("SavedStarGift", vocVar, inputSerializedData, i, z);
    }
}
