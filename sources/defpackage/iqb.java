package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class iqb extends TLObject {
    public long access_hash;
    public jqb admin_rights;
    public boolean autotranslation;
    public TLRPC.TL_chatBannedRights banned_rights;
    public long bot_verification_icon;
    public boolean broadcast;
    public boolean broadcast_messages_allowed;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean collapsed_in_dialogs;
    public dnc color;
    public boolean creator;
    public int date;
    public boolean deactivated;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public rwb emoji_status;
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
    public c0c migrated_to;
    public boolean min;
    public boolean monoforum;
    public boolean noforwards;
    public int participants_count;
    public wsb photo;
    public int pinned_msg_id;
    public dnc profile_color;
    public boolean restricted;
    public boolean scam;
    public long send_paid_messages_stars;
    public boolean signature_profiles;
    public boolean signatures;
    public boolean slowmode_enabled;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public grc stories_max_id;
    public boolean stories_unavailable;
    public String title;
    public String username;
    public boolean verified;
    public int version;
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public ArrayList<sad> usernames = new ArrayList<>();

    public static iqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject iqbVar;
        switch (i) {
            case -2107528095:
                iqbVar = new iqb();
                break;
            case -2094689180:
                iqbVar = new iqb();
                break;
            case -2059962289:
                iqbVar = new itb((byte) 2);
                break;
            case -1903702824:
                iqbVar = new iqb();
                break;
            case -1795845413:
                iqbVar = new iqb();
                break;
            case -1683826688:
                iqbVar = new xtb();
                break;
            case -1588737454:
                iqbVar = new TLRPC.TL_channel_layer67();
                break;
            case -930515796:
                iqbVar = new TLRPC.TL_channel_layer92();
                break;
            case -753232354:
                iqbVar = new iqb();
                break;
            case -727763770:
                iqbVar = new iqb();
                break;
            case -652419756:
                iqbVar = new TLRPC.TL_chat_layer92();
                break;
            case -536241993:
                iqbVar = new iqb();
                break;
            case -83047359:
                iqbVar = new aub((byte) 1);
                break;
            case -46343496:
                iqbVar = new iqb();
                break;
            case -29067075:
                iqbVar = new iqb();
                break;
            case -26717355:
                iqbVar = new iqb();
                break;
            case 120753115:
                iqbVar = new aub((byte) 0);
                break;
            case 179174543:
                iqbVar = new iqb();
                break;
            case 213142300:
                iqbVar = new TLRPC.TL_channel_layer72();
                break;
            case 399807445:
                iqbVar = new iqb();
                break;
            case 427944574:
                iqbVar = new TLRPC.TL_channel_layer166();
                break;
            case 473084188:
                iqbVar = new iqb();
                break;
            case 681420594:
                iqbVar = new itb((byte) 0);
                break;
            case 693512293:
                iqbVar = new xtb();
                break;
            case 763724588:
                iqbVar = new itb((byte) 1);
                break;
            case 1004149726:
                iqbVar = new TLRPC.TL_chat_layer131();
                break;
            case 1103884886:
                iqbVar = new iqb();
                break;
            case 1158377749:
                iqbVar = new TLRPC.TL_channel_layer77();
                break;
            case 1260090630:
                iqbVar = new TLRPC.TL_channel_layer48();
                break;
            case 1307772980:
                iqbVar = new iqb();
                break;
            case 1704108455:
                iqbVar = new iqb();
                break;
            case 1710221652:
                iqbVar = new iqb();
                break;
            case 1737397639:
                iqbVar = new TLRPC.TL_channel_old();
                break;
            case 1855757255:
                iqbVar = new TLRPC.TL_chat_old();
                break;
            case 1930607688:
                iqbVar = new TLRPC.TL_chat_old2();
                break;
            case 1954681982:
                iqbVar = new iqb();
                break;
            case 2060538432:
                iqbVar = new iqb();
                break;
            default:
                iqbVar = null;
                break;
        }
        return (iqb) TLObject.TLdeserialize("Chat", iqbVar, inputSerializedData, i, z);
    }
}
