package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public abstract class fwc extends TLObject {
    public ArrayList<hwc> attributes = new ArrayList<>();
    public boolean auction;
    public String auction_slug;
    public int auction_start_date;
    public int availability_issued;
    public int availability_remains;
    public long availability_resale;
    public int availability_total;
    public jxc background;
    public boolean birthday;
    public boolean burned;
    public boolean can_upgrade;
    public long convert_stars;
    public int craft_chance_permille;
    public boolean crafted;
    public int fee_bps;
    public int first_sale_date;
    public boolean fixed_sale;
    public int flags;
    public String gift_address;
    public long gift_id;
    public int gifts_per_round;
    public bnc host_id;
    public long id;
    public boolean is_new;
    public int last_sale_date;
    public boolean limited;
    public boolean limited_per_user;
    public int locked_until_date;
    public boolean my_sale;
    public int num;
    public long offer_min_amount;
    public int offer_min_stars;
    public boolean onchain_sale;
    public String owner_address;
    public bnc owner_id;
    public String owner_name;
    public dnc peer_color;
    public boolean peer_color_available;
    public int per_user_remains;
    public int per_user_total;
    public bnc released_by;
    public boolean require_premium;
    public boolean resale_ton_only;
    public ArrayList<xxc> resell_amount;
    public long resell_min_stars;
    public String slug;
    public boolean sold_out;
    public long stars;
    public TLRPC.Document sticker;
    public boolean theme_available;
    public bnc theme_peer;
    public String title;
    public long upgrade_stars;
    public int upgrade_variants;
    public long value_amount;
    public String value_currency;
    public long value_usd_amount;
    public long value_week_ago_usd_amount;

    public static fwc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fwcVar;
        switch (i) {
            case -2136190013:
                fwcVar = new fwc();
                break;
            case -2047825459:
                fwcVar = new TL_stars.TL_starGiftUnique_layer233();
                break;
            case -2027863662:
                fwcVar = new fwc();
                break;
            case -1365150482:
                fwcVar = new TL_stars.TL_starGift_layer190();
                break;
            case -1329630181:
                fwcVar = new TL_stars.TL_starGiftUnique_layer219();
                break;
            case -970274264:
                fwcVar = new fwc();
                break;
            case -957108301:
                fwcVar = new fwc();
                break;
            case -218202550:
                fwcVar = new TL_stars.TL_starGiftUnique_layer198();
                break;
            case -164136786:
                fwcVar = new TL_stars.TL_starGiftUnique_layer210();
                break;
            case 12386139:
                fwcVar = new fwc();
                break;
            case 46953416:
                fwcVar = new fwc();
                break;
            case 463097215:
                fwcVar = new TL_stars.TL_starGift_layer219();
                break;
            case 468707429:
                fwcVar = new TL_stars.TL_starGiftUnique_layer214();
                break;
            case 648369470:
                fwcVar = new TL_stars.TL_starGiftUnique_layer213();
                break;
            case 825922887:
                fwcVar = new fwc();
                break;
            case 880997154:
                fwcVar = new TL_stars.TL_starGiftUnique_layer197();
                break;
            case 973640632:
                fwcVar = new TL_stars.TL_starGiftUnique_layer215();
                break;
            case 975654224:
                fwcVar = new TL_stars.TL_starGiftUnique_layer211();
                break;
            case 1237678029:
                fwcVar = new fwc();
                break;
            case 1413083032:
                fwcVar = new TL_stars.TL_starGiftUnique_layer234_old();
                break;
            case 1453155529:
                fwcVar = new fwc();
                break;
            case 1549979985:
                fwcVar = new TL_stars.TL_starGiftUnique_layer202();
                break;
            case 1678891913:
                fwcVar = new TL_stars.TL_starGiftUnique_layer206();
                break;
            case 1779697613:
                fwcVar = new TL_stars.TL_starGiftUnique_layer196();
                break;
            case 2139438098:
                fwcVar = new fwc();
                break;
            default:
                fwcVar = null;
                break;
        }
        return (fwc) TLObject.TLdeserialize("StarGift", fwcVar, inputSerializedData, i, z);
    }
}
