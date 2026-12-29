package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class dxb extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public wtb bot_verification;
    public y6c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public ukc default_send_as;
    public TLRPC.StickerSet emojiset;
    public o2c exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public ukc groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public qwb location;
    public pnc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public zkc notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public tyb participants;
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
    public hrc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public TLRPC.StickerSet stickerset;
    public flc stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public m4d wallpaper;
    public ArrayList<wsb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public yyb available_reactions = new TLObject();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<uzb> linked_peers = new ArrayList<>();

    public static dxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dxbVar;
        switch (i) {
            case -1977734781:
                dxbVar = new dxb();
                break;
            case -1781833897:
                dxbVar = new TLRPC.TL_channelFull_layer70();
                break;
            case -1749097118:
                dxbVar = new TLRPC.TL_channelFull_layer52();
                break;
            case -1736252138:
                dxbVar = new TLRPC.TL_channelFull_layer101();
                break;
            case -1640751649:
                dxbVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                dxbVar = new dxb();
                break;
            case -1605464774:
                dxbVar = new dxb();
                break;
            case -1146407795:
                dxbVar = new dxb();
                break;
            case -1009430225:
                dxbVar = new TLRPC.TL_channelFull_layer67();
                break;
            case -993731264:
                dxbVar = new dxb();
                break;
            case -908914376:
                dxbVar = new dxb();
                break;
            case -877254512:
                dxbVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                dxbVar = new dxb();
                break;
            case -779165146:
                dxbVar = new TLRPC.TL_chatFull_layer144();
                break;
            case -529258018:
                dxbVar = new dxb();
                break;
            case -516145888:
                dxbVar = new TLRPC.TL_channelFull_layer139();
                break;
            case -455036259:
                dxbVar = new dxb();
                break;
            case -374179305:
                dxbVar = new dxb();
                break;
            case -362240487:
                dxbVar = new TLRPC.TL_channelFull_layer144();
                break;
            case -304961647:
                dxbVar = new TLRPC.TL_chatFull_layer92();
                break;
            case -281384243:
                dxbVar = new dxb();
                break;
            case -261341160:
                dxbVar = new dxb();
                break;
            case -253335766:
                dxbVar = new dxb();
                break;
            case -231385849:
                dxbVar = new dxb();
                break;
            case -213431562:
                dxbVar = new dxb();
                break;
            case -88925533:
                dxbVar = new TLRPC.TL_channelFull_old();
                break;
            case 56920439:
                dxbVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                dxbVar = new dxb();
                break;
            case 254528367:
                dxbVar = new dxb();
                break;
            case 277964371:
                dxbVar = new TLRPC.TL_channelFull_layer103();
                break;
            case 401891279:
                dxbVar = new TLRPC.TL_channelFull_layer71();
                break;
            case 461151667:
                dxbVar = new dxb();
                break;
            case 478652186:
                dxbVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                dxbVar = new dxb();
                break;
            case 625524791:
                dxbVar = new dxb();
                break;
            case 640893467:
                dxbVar = new dxb();
                break;
            case 763976820:
                dxbVar = new TLRPC.TL_channelFull_layer110();
                break;
            case 771925524:
                dxbVar = new TLRPC.TL_chatFull_layer87();
                break;
            case 793980732:
                dxbVar = new dxb();
                break;
            case 1153455271:
                dxbVar = new dxb();
                break;
            case 1185349556:
                dxbVar = new dxb();
                break;
            case 1235264985:
                dxbVar = new dxb();
                break;
            case 1304281241:
                dxbVar = new dxb();
                break;
            case 1389789291:
                dxbVar = new dxb();
                break;
            case 1418477459:
                dxbVar = new dxb();
                break;
            case 1449537070:
                dxbVar = new dxb();
                break;
            case 1506802019:
                dxbVar = new dxb();
                break;
            case 1745581884:
                dxbVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                dxbVar = new dxb();
                break;
            case 1915758525:
                dxbVar = new dxb();
                break;
            case 1991201921:
                dxbVar = new TLRPC.TL_channelFull_layer72();
                break;
            case 2055070967:
                dxbVar = new dxb();
                break;
            default:
                dxbVar = null;
                break;
        }
        return (dxb) TLObject.TLdeserialize("ChatFull", dxbVar, inputSerializedData, i, z);
    }
}
