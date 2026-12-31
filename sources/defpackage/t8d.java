package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class t8d extends TLObject {
    public String about;
    public elb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public jqb bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public jqb bot_group_admin_rights;
    public qlb bot_info;
    public long bot_manager_id;
    public xmb bot_profile_widget;
    public ymb bot_verification;
    public enb business_away_message;
    public mnb business_greeting_message;
    public nnb business_intro;
    public onb business_location;
    public rnb business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public ivb disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public lqc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public TLRPC.TL_textWithEntities note;
    public knc notify_settings;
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
    public nnc settings;
    public qvc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public wxc starref_program;
    public dyc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public dyc stars_rating;
    public qnc stories;
    public boolean stories_pinned_available;
    public dtb theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public s8d user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public oud wallet_card;
    public ibd wallpaper;
    public boolean wallpaper_overridden;

    public static t8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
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
                tLObject = new TLObject();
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
        return (t8d) TLObject.TLdeserialize("UserFull", tLObject, inputSerializedData, i, z);
    }
}
