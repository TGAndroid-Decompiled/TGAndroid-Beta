package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class s8d extends TLObject {
    public long access_hash;
    public boolean apply_min_photo;
    public boolean bot;
    public int bot_active_users;
    public boolean bot_attach_menu;
    public boolean bot_business;
    public boolean bot_can_edit;
    public boolean bot_can_manage_bots;
    public boolean bot_chat_history;
    public boolean bot_forum_can_manage_topics;
    public boolean bot_forum_sidebar;
    public boolean bot_forum_view;
    public boolean bot_guard;
    public boolean bot_has_main_app;
    public int bot_info_version;
    public boolean bot_inline_geo;
    public String bot_inline_placeholder;
    public boolean bot_menu_webview;
    public boolean bot_nochats;
    public long bot_verification_icon;
    public boolean close_friend;
    public dnc color;
    public boolean contact;
    public boolean contact_require_premium;
    public boolean deleted;
    public rwb emoji_status;
    public boolean fake;
    public String first_name;
    public int flags;
    public int flags2;
    public long fromMessageDialogId;
    public int fromMessageId;
    public long id;
    public String last_name;
    public long linked_community_id;
    public boolean min;
    public boolean mutual_contact;
    public String phone;
    public q9d photo;
    public boolean premium;
    public dnc profile_color;
    public boolean scam;
    public boolean self;
    public long send_paid_messages_stars;
    public t9d status;
    public boolean stories_hidden;
    public grc stories_max_id;
    public boolean stories_unavailable;
    public boolean support;
    public String username;
    public boolean verified;
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public ArrayList<sad> usernames = new ArrayList<>();

    public static s8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject s8dVar;
        switch (i) {
            case -2093920310:
                s8dVar = new s8d();
                break;
            case -1885878744:
                s8dVar = new s8d();
                break;
            case -1820043071:
                s8dVar = new s8d();
                break;
            case -1414139616:
                s8dVar = new s8d();
                break;
            case -1313289085:
                s8dVar = new s8d();
                break;
            case -1298475060:
                s8dVar = new TLRPC.TL_userDeleted_old();
                break;
            case -894214632:
                s8dVar = new TLRPC.TL_userContact_old2();
                break;
            case -787638374:
                s8dVar = new had((byte) 2);
                break;
            case -742634630:
                s8dVar = new s8d();
                break;
            case -704549510:
                s8dVar = new TLRPC.TL_userDeleted_old2();
                break;
            case -640891665:
                s8dVar = new TLRPC.TL_userRequest_old2();
                break;
            case -346018011:
                s8dVar = new TLRPC.TL_user_layer166();
                break;
            case -218397927:
                s8dVar = new TLRPC.TL_userContact_old();
                break;
            case 34280482:
                s8dVar = new s8d();
                break;
            case 123533224:
                s8dVar = new TLRPC.TL_userForeign_old2();
                break;
            case 476112392:
                s8dVar = new TLRPC.TL_userSelf_old3();
                break;
            case 537022650:
                s8dVar = new s8d();
                break;
            case 559694904:
                s8dVar = new s8d();
                break;
            case 585404530:
                s8dVar = new had((byte) 1);
                break;
            case 585682608:
                s8dVar = new TLRPC.TL_userRequest_old();
                break;
            case 773059779:
                s8dVar = new had((byte) 0);
                break;
            case 829899656:
                s8dVar = new s8d();
                break;
            case 1073147056:
                s8dVar = new s8d();
                break;
            case 1262928766:
                s8dVar = new s8d();
                break;
            case 1340722400:
                s8dVar = new TLRPC.TL_user_layer185();
                break;
            case 1377093789:
                s8dVar = new TLRPC.TL_userForeign_old();
                break;
            case 1570352622:
                s8dVar = new s8d();
                break;
            case 1879553105:
                s8dVar = new TLRPC.TL_userSelf_old2();
                break;
            case 1912944108:
                s8dVar = new TLRPC.TL_userSelf_old();
                break;
            default:
                s8dVar = null;
                break;
        }
        return (s8d) TLObject.TLdeserialize("User", s8dVar, inputSerializedData, i, z);
    }
}
