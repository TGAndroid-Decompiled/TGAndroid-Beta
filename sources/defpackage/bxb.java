package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bxb extends TLObject {
    public long access_hash;
    public TLRPC.TL_chatAdminRights admin_rights;
    public boolean autotranslation;
    public TLRPC.TL_chatBannedRights banned_rights;
    public long bot_verification_icon;
    public boolean broadcast;
    public boolean broadcast_messages_allowed;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean collapsed_in_dialogs;
    public TLRPC.PeerColor color;
    public boolean creator;
    public int date;
    public boolean deactivated;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public TLRPC.EmojiStatus emoji_status;
    public boolean fake;
    public int flags;
    public int flags2;
    public boolean forum;
    public boolean forum_sidebar;
    public boolean forum_tabs;
    public long fromMessageDialogId;
    public int fromMessageId;
    public boolean gigagroup;
    public boolean has_geo;
    public boolean has_link;
    public long id;
    public boolean in_news;
    public boolean join_request;
    public boolean join_to_send;
    public boolean kicked;
    public boolean left;
    public int level;
    public long linked_community_id;
    public long linked_monoforum_id;
    public boolean megagroup;
    public y4c migrated_to;
    public boolean min;
    public boolean monoforum;
    public boolean noforwards;
    public int participants_count;
    public TLRPC.ChatPhoto photo;
    public int pinned_msg_id;
    public TLRPC.PeerColor profile_color;
    public boolean restricted;
    public boolean scam;
    public long send_paid_messages_stars;
    public boolean signature_profiles;
    public boolean signatures;
    public boolean slowmode_enabled;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public doc stories_max_id;
    public boolean stories_unavailable;
    public String title;
    public String username;
    public boolean verified;
    public int version;
    public ArrayList<ooc> restriction_reason = new ArrayList<>();
    public ArrayList<a4d> usernames = new ArrayList<>();

    public static bxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bxbVar;
        switch (i) {
            case -2107528095:
                bxbVar = new bxb();
                break;
            case -2094689180:
                bxbVar = new bxb();
                break;
            case -2059962289:
                bxbVar = new hzb((byte) 2);
                break;
            case -1903702824:
                bxbVar = new TLRPC.TL_channel_layer167();
                break;
            case -1795845413:
                bxbVar = new TLRPC.TL_channel_layer165();
                break;
            case -1683826688:
                bxbVar = new nzb();
                break;
            case -1588737454:
                bxbVar = new TLRPC.TL_channel_layer67();
                break;
            case -930515796:
                bxbVar = new TLRPC.TL_channel_layer92();
                break;
            case -753232354:
                bxbVar = new TLRPC.TL_channel_layer131();
                break;
            case -727763770:
                bxbVar = new bxb();
                break;
            case -652419756:
                bxbVar = new TLRPC.TL_chat_layer92();
                break;
            case -536241993:
                bxbVar = new TLRPC.TL_channel_layer199();
                break;
            case -83047359:
                bxbVar = new TLRPC.TL_chatForbidden_old();
                break;
            case -46343496:
                bxbVar = new bxb();
                break;
            case -29067075:
                bxbVar = new TLRPC.TL_channel_layer195();
                break;
            case -26717355:
                bxbVar = new TLRPC.TL_channel_layer216();
                break;
            case 120753115:
                bxbVar = new bxb();
                break;
            case 179174543:
                bxbVar = new TLRPC.TL_channel_layer185();
                break;
            case 213142300:
                bxbVar = new TLRPC.TL_channel_layer72();
                break;
            case 399807445:
                bxbVar = new bxb();
                break;
            case 427944574:
                bxbVar = new TLRPC.TL_channel_layer166();
                break;
            case 473084188:
                bxbVar = new bxb();
                break;
            case 681420594:
                bxbVar = new hzb((byte) 0);
                break;
            case 693512293:
                bxbVar = new nzb();
                break;
            case 763724588:
                bxbVar = new hzb((byte) 1);
                break;
            case 1004149726:
                bxbVar = new TLRPC.TL_chat_layer131();
                break;
            case 1103884886:
                bxbVar = new bxb();
                break;
            case 1158377749:
                bxbVar = new TLRPC.TL_channel_layer77();
                break;
            case 1260090630:
                bxbVar = new TLRPC.TL_channel_layer48();
                break;
            case 1307772980:
                bxbVar = new TLRPC.TL_channel_layer104();
                break;
            case 1704108455:
                bxbVar = new bxb();
                break;
            case 1710221652:
                bxbVar = new bxb();
                break;
            case 1737397639:
                bxbVar = new TLRPC.TL_channel_old();
                break;
            case 1855757255:
                bxbVar = new TLRPC.TL_chat_old();
                break;
            case 1930607688:
                bxbVar = new TLRPC.TL_chat_old2();
                break;
            case 1954681982:
                bxbVar = new TLRPC.TL_channel_layer203();
                break;
            case 2060538432:
                bxbVar = new bxb();
                break;
            default:
                bxbVar = null;
                break;
        }
        return (bxb) TLObject.TLdeserialize("Chat", bxbVar, inputSerializedData, i, z);
    }
}
