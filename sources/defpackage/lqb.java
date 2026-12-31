package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class lqb extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public ymb bot_verification;
    public c2c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public bnc default_send_as;
    public rzc emojiset;
    public kxb exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public bnc groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public xpb location;
    public lqc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public knc notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public rsb participants;
    public int participants_count;
    public boolean participants_hidden;
    public int pinned_msg_id;
    public int pts;
    public int reactions_limit;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int requests_pending;
    public boolean restricted_sponsored;
    public long send_paid_messages_stars;
    public qvc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public rzc stickerset;
    public qnc stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public ibd wallpaper;
    public ArrayList<qlb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public zsb available_reactions = new TLObject();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<eub> linked_peers = new ArrayList<>();

    public static lqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        lqb lqbVar;
        switch (i) {
            case -1977734781:
                lqbVar = new lqb();
                break;
            case -1781833897:
                lqbVar = new lqb();
                lqbVar.pts = 0;
                break;
            case -1749097118:
                lqbVar = new TLRPC.TL_channelFull_layer52();
                break;
            case -1736252138:
                lqbVar = new TLRPC.TL_channelFull_layer101();
                break;
            case -1640751649:
                lqbVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                lqbVar = new lqb();
                break;
            case -1605464774:
                lqbVar = new lqb();
                break;
            case -1146407795:
                lqbVar = new lqb();
                break;
            case -1009430225:
                lqbVar = new TLRPC.TL_channelFull_layer67();
                break;
            case -993731264:
                lqbVar = new lqb();
                break;
            case -908914376:
                lqbVar = new lqb();
                break;
            case -877254512:
                lqbVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                lqbVar = new lqb();
                break;
            case -779165146:
                lqbVar = new lqb();
                break;
            case -529258018:
                lqbVar = new lqb();
                break;
            case -516145888:
                lqbVar = new lqb();
                break;
            case -455036259:
                lqbVar = new lqb();
                break;
            case -374179305:
                lqbVar = new lqb();
                break;
            case -362240487:
                lqbVar = new lqb();
                break;
            case -304961647:
                lqbVar = new lqb();
                lqbVar.about = "";
                break;
            case -281384243:
                lqbVar = new lqb();
                break;
            case -261341160:
                lqbVar = new lqb();
                break;
            case -253335766:
                lqbVar = new lqb();
                break;
            case -231385849:
                lqbVar = new lqb();
                break;
            case -213431562:
                lqbVar = new lqb();
                break;
            case -88925533:
                lqbVar = new TLRPC.TL_channelFull_old();
                break;
            case 56920439:
                lqbVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                lqbVar = new lqb();
                break;
            case 254528367:
                lqbVar = new lqb();
                break;
            case 277964371:
                lqbVar = new TLRPC.TL_channelFull_layer103();
                break;
            case 401891279:
                lqbVar = new lqb();
                lqbVar.pts = 0;
                break;
            case 461151667:
                lqbVar = new lqb();
                break;
            case 478652186:
                lqbVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                lqbVar = new lqb();
                break;
            case 625524791:
                lqbVar = new lqb();
                break;
            case 640893467:
                lqbVar = new lqb();
                break;
            case 763976820:
                lqbVar = new TLRPC.TL_channelFull_layer110();
                break;
            case 771925524:
                lqbVar = new lqb();
                lqbVar.about = "";
                break;
            case 793980732:
                lqbVar = new lqb();
                break;
            case 1153455271:
                lqbVar = new lqb();
                break;
            case 1185349556:
                lqbVar = new lqb();
                break;
            case 1235264985:
                lqbVar = new lqb();
                break;
            case 1304281241:
                lqbVar = new lqb();
                break;
            case 1389789291:
                lqbVar = new lqb();
                break;
            case 1418477459:
                lqbVar = new lqb();
                break;
            case 1449537070:
                lqbVar = new lqb();
                break;
            case 1506802019:
                lqbVar = new lqb();
                break;
            case 1745581884:
                lqbVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                lqbVar = new lqb();
                break;
            case 1915758525:
                lqbVar = new lqb();
                break;
            case 1991201921:
                lqbVar = new lqb();
                lqbVar.pts = 0;
                break;
            case 2055070967:
                lqbVar = new lqb();
                break;
            default:
                lqbVar = null;
                break;
        }
        return (lqb) TLObject.TLdeserialize("ChatFull", lqbVar, inputSerializedData, i, z);
    }
}
