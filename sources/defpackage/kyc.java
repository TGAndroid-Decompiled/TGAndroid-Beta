package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public abstract class kyc extends TLObject {
    public int ads_proceeds_from_date;
    public int ads_proceeds_to_date;
    public byte[] bot_payload;
    public boolean business_transfer;
    public int date;
    public String description;
    public boolean failed;
    public int flags;
    public boolean floodskip;
    public int floodskip_number;
    public boolean gift;
    public int giveaway_post_id;
    public String id;
    public int msg_id;
    public boolean offer;
    public boolean paid_message;
    public int paid_messages;
    public lyc peer;
    public boolean pending;
    public boolean phonegroup_message;
    public ocd photo;
    public boolean posts_search;
    public boolean premium_gift;
    public int premium_gift_months;
    public boolean reaction;
    public bnc received_by;
    public boolean refund;
    public bnc sent_by;
    public fwc stargift;
    public boolean stargift_auction_bid;
    public boolean stargift_drop_original_details;
    public boolean stargift_prepaid_upgrade;
    public boolean stargift_resale;
    public boolean stargift_upgrade;
    public xxc starref_amount;
    public int starref_commission_permille;
    public bnc starref_peer;
    public int story_id;
    public boolean subscription;
    public int subscription_period;
    public String title;
    public int transaction_date;
    public String transaction_url;
    public xxc amount = zbi.b(0);
    public ArrayList<gfc> extended_media = new ArrayList<>();

    public static kyc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject kycVar;
        switch (i) {
            case -1549805238:
                kycVar = new kyc();
                break;
            case -1442789224:
                kycVar = new vyc((byte) 1);
                break;
            case -865044046:
                kycVar = new vyc((byte) 0);
                break;
            case -321582812:
                kycVar = new TL_stars.TL_starsTransaction_layer199_2();
                break;
            case -294313259:
                kycVar = new kyc();
                break;
            case 178185410:
                kycVar = new kyc();
                break;
            case 325426864:
                kycVar = new kyc();
                break;
            case 766853519:
                kycVar = new kyc();
                break;
            case 903148150:
                kycVar = new kyc();
                break;
            case 1093423351:
                kycVar = new kyc();
                break;
            case 1127934763:
                kycVar = new kyc();
                break;
            case 1692387622:
                kycVar = new kyc();
                break;
            default:
                kycVar = null;
                break;
        }
        return (kyc) TLObject.TLdeserialize("StarsTransaction", kycVar, inputSerializedData, i, z);
    }
}
