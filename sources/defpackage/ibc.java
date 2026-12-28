package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ibc extends TLObject {
    public String address;
    public long amount;
    public h4c call;
    public long channel_id;
    public long chat_id;
    public long cryptoAmount;
    public String cryptoCurrency;
    public String currency;
    public int days;
    public int duration;
    public TLRPC.DecryptedMessageAction encryptedAction;
    public int flags;
    public TLRPC.UserProfilePhoto newUserPhoto;
    public TLRPC.Photo photo;
    public xic reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public s1d wallpaper;

    public static ibc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.TL_messageActionGiftPremium_layer216 tL_messageActionGiftPremium_layer216;
        switch (i) {
            case -2132731265:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -2068281992:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -2015170219:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1892568281:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1834538890:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1825969613:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1799538451:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1787656893:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1781355374:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1780625559:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1780220945:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1776926890:
                tL_messageActionGiftPremium_layer216 = new ndc((byte) 1);
                break;
            case -1730095465:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1682706620:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1650340500:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1615153660:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1539362612:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1503425638:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1475391004:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1465661799:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1441072131:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1434950843:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1410748418:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionBotAllowed_layer153();
                break;
            case -1407246387:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1394619519:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1341372510:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1336546578:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1333866363:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1316338916:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1297179892:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1281329567:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1262252875:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1247687078:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1230047312:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1189364422:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1136350937:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1126755303:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1119368275:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1082301070:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1065845395:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionSetSameChatWallPaper();
                break;
            case -1064024032:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -1043140154:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -988359047:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -970673810:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -940721021:
                ?? ibcVar = new ibc();
                ibcVar.list = new ArrayList<>();
                tL_messageActionGiftPremium_layer216 = ibcVar;
                break;
            case -935499028:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionGiftPremium_layer189();
                break;
            case -872240531:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -864265079:
                ?? ibcVar2 = new ibc();
                ibcVar2.completed = new ArrayList<>();
                ibcVar2.incompleted = new ArrayList<>();
                tL_messageActionGiftPremium_layer216 = ibcVar2;
                break;
            case -758129906:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -648257196:
                ?? ibcVar3 = new ibc();
                ibcVar3.types = new ArrayList<>();
                tL_messageActionGiftPremium_layer216 = ibcVar3;
                break;
            case -614898352:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -519864430:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -511160261:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -452349573:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -423422686:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -404267113:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionAttachMenuBotAllowed();
                break;
            case -366202413:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -365344535:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -339958837:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -293988970:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -229775366:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -202219658:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -123931160:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -85549226:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case -25742243:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionRequestedPeer_layer168();
                break;
            case -6288180:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 29007925:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionPhoneNumberRequest();
                break;
            case 51520707:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 139818551:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 228168278:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 365886720:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 375414334:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 638024601:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 715107781:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 747579941:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 775611918:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionStarGiftUnique_layer210();
                break;
            case 805187450:
                ?? ibcVar4 = new ibc();
                ibcVar4.other_participants = new ArrayList<>();
                tL_messageActionGiftPremium_layer216 = ibcVar4;
                break;
            case 827428507:
                tL_messageActionGiftPremium_layer216 = new tdc();
                break;
            case 834962247:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 858499565:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 888627955:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 888697961:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 966161628:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1007897979:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1042781114:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1080663248:
                tL_messageActionGiftPremium_layer216 = new ndc((byte) 0);
                break;
            case 1102307842:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1145726312:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1171632161:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1192749220:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1205698681:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1217033015:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1223234306:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1250688640:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1345295095:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1348510708:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1371385889:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1431655760:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionUserJoined();
                break;
            case 1431655761:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionUserUpdatedPhoto();
                break;
            case 1431655762:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionTTLChange();
                break;
            case 1431655767:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionCreatedBroadcastList();
                break;
            case 1431655925:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionLoginUnknownLocation();
                break;
            case 1431655927:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageEncryptedAction();
                break;
            case 1456486804:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionGiftCode_layer216();
                break;
            case 1474192222:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1562426088:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1581055051:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionChatAddUser_old();
                break;
            case 1737240073:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1777932024:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1818391802:
                tL_messageActionGiftPremium_layer216 = new TLRPC.TL_messageActionGiftPremium_layer216();
                break;
            case 1940760427:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 1991897370:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 2000845012:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 2047704898:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 2115768711:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            case 2144015272:
                tL_messageActionGiftPremium_layer216 = new ibc();
                break;
            default:
                tL_messageActionGiftPremium_layer216 = null;
                break;
        }
        return (ibc) TLObject.TLdeserialize("MessageAction", tL_messageActionGiftPremium_layer216, inputSerializedData, i, z);
    }
}
