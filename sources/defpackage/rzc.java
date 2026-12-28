package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public abstract class rzc extends TLObject {
    public String about;
    public gqb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public TLRPC.TL_chatAdminRights bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public TLRPC.TL_chatAdminRights bot_group_admin_rights;
    public oqb bot_info;
    public long bot_manager_id;
    public nrb bot_profile_widget;
    public orb bot_verification;
    public qrb business_away_message;
    public xrb business_greeting_message;
    public yrb business_intro;
    public zrb business_location;
    public csb business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public lyb disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public xkc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public TLRPC.TL_textWithEntities note;
    public hic notify_settings;
    public long personal_channel_id;
    public int personal_channel_message;
    public TLRPC.Photo personal_photo;
    public boolean phone_calls_available;
    public boolean phone_calls_private;
    public int pinned_msg_id;
    public String private_forward_name;
    public TLRPC.Photo profile_photo;
    public boolean read_dates_private;
    public TLRPC.Document saved_music;
    public long send_paid_messages_stars;
    public kic settings;
    public poc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public kqc starref_program;
    public oqc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public oqc stars_rating;
    public nic stories;
    public boolean stories_pinned_available;
    public uwb theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public qzc user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public TL_wallet.card wallet_card;
    public s1d wallpaper;
    public boolean wallpaper_overridden;

    public static rzc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1938625919:
                tLObject = new TLObject();
                break;
            case -1901811583:
                tLObject = new TLRPC.TL_userFull_layer98();
                break;
            case -1813324973:
                tLObject = new TLObject();
                break;
            case -1751309450:
                tLObject = new TLObject();
                break;
            case -1712881595:
                tLObject = new TLObject();
                break;
            case -1607745218:
                tLObject = new TLObject();
                break;
            case -1190384899:
                tLObject = new TLObject();
                break;
            case -1179571092:
                tLObject = new TLObject();
                break;
            case -994968513:
                tLObject = new TLObject();
                break;
            case -982010451:
                tLObject = new TLObject();
                break;
            case -862357728:
                tLObject = new TLObject();
                break;
            case -818518751:
                tLObject = new TLObject();
                break;
            case -769438048:
                tLObject = new TLObject();
                break;
            case -694681851:
                tLObject = new TLRPC.TL_userFull_layer134();
                break;
            case -302941166:
                tLObject = new TLRPC.TL_userFull_layer123();
                break;
            case -120378643:
                tLObject = new TLObject();
                break;
            case 114026053:
                tLObject = new TLObject();
                break;
            case 315061421:
                tLObject = new TLObject();
                break;
            case 328899191:
                tLObject = new TLRPC.TL_userFull_layer131();
                break;
            case 525919081:
                tLObject = new TLObject();
                break;
            case 587153029:
                tLObject = new TLObject();
                break;
            case 702447806:
                tLObject = new TLObject();
                break;
            case 1071128104:
                tLObject = new TLObject();
                break;
            case 1301765052:
                tLObject = new TLObject();
                break;
            case 1340198022:
                tLObject = new TLRPC.TL_userFull_layer162();
                break;
            case 1951750604:
                tLObject = new TLRPC.TL_userFull_layer101();
                break;
            case 2120470047:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (rzc) TLObject.TLdeserialize("UserFull", tLObject, inputSerializedData, i, z);
    }
}
