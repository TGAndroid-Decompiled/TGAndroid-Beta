package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class gac extends TLObject {
    public String address;
    public long amount;
    public c2c call;
    public long channel_id;
    public long chat_id;
    public long cryptoAmount;
    public String cryptoCurrency;
    public String currency;
    public int days;
    public int duration;
    public TLRPC.DecryptedMessageAction encryptedAction;
    public int flags;
    public q9d newUserPhoto;
    public TLRPC.Photo photo;
    public aoc reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public ibd wallpaper;

    public static gac TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.TL_messageActionGiftCode_layer189 tL_messageActionGiftCode_layer189;
        switch (i) {
            case -2132731265:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -2068281992:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -2015170219:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1892568281:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1834538890:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1825969613:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1799538451:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1787656893:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 4);
                break;
            case -1781355374:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1780625559:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1780220945:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1776926890:
                tL_messageActionGiftCode_layer189 = new qcc((byte) 1);
                break;
            case -1730095465:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1682706620:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1650340500:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1615153660:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1539362612:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1503425638:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1475391004:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1465661799:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1441072131:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1434950843:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1410748418:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1407246387:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1394619519:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 1);
                break;
            case -1341372510:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1336546578:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1333866363:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1316338916:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1297179892:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1281329567:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1262252875:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1247687078:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1230047312:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1189364422:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1136350937:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1126755303:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1119368275:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1082301070:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1065845395:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1064024032:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -1043140154:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -988359047:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -970673810:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -940721021:
                ?? gacVar = new gac();
                gacVar.list = new ArrayList<>();
                tL_messageActionGiftCode_layer189 = gacVar;
                break;
            case -935499028:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -872240531:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -864265079:
                ?? gacVar2 = new gac();
                gacVar2.completed = new ArrayList<>();
                gacVar2.incompleted = new ArrayList<>();
                tL_messageActionGiftCode_layer189 = gacVar2;
                break;
            case -758129906:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -648257196:
                ?? gacVar3 = new gac();
                gacVar3.types = new ArrayList<>();
                tL_messageActionGiftCode_layer189 = gacVar3;
                break;
            case -614898352:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -519864430:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -511160261:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -452349573:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -423422686:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 5);
                break;
            case -404267113:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -366202413:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -365344535:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -339958837:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -293988970:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -229775366:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -202219658:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -123931160:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -85549226:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case -25742243:
                tL_messageActionGiftCode_layer189 = new wcc();
                break;
            case -6288180:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 29007925:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionPhoneNumberRequest();
                break;
            case 51520707:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 139818551:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 228168278:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 365886720:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 375414334:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 638024601:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 0);
                break;
            case 715107781:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 747579941:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 775611918:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 2);
                break;
            case 805187450:
                ?? gacVar4 = new gac();
                gacVar4.other_participants = new ArrayList<>();
                tL_messageActionGiftCode_layer189 = gacVar4;
                break;
            case 827428507:
                tL_messageActionGiftCode_layer189 = new wcc();
                break;
            case 834962247:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 858499565:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 888627955:
                tL_messageActionGiftCode_layer189 = new mdc((byte) 3);
                break;
            case 888697961:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 966161628:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1007897979:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1042781114:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1080663248:
                tL_messageActionGiftCode_layer189 = new qcc((byte) 0);
                break;
            case 1102307842:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1145726312:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1171632161:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1192749220:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1205698681:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1217033015:
                tL_messageActionGiftCode_layer189 = new sac((byte) 0);
                break;
            case 1223234306:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1250688640:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1345295095:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1348510708:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1371385889:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1431655760:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionUserJoined();
                break;
            case 1431655761:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionUserUpdatedPhoto();
                break;
            case 1431655762:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionTTLChange();
                break;
            case 1431655767:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionCreatedBroadcastList();
                break;
            case 1431655925:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionLoginUnknownLocation();
                break;
            case 1431655927:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageEncryptedAction();
                break;
            case 1456486804:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1474192222:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1562426088:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1581055051:
                tL_messageActionGiftCode_layer189 = new sac((byte) 1);
                break;
            case 1737240073:
                tL_messageActionGiftCode_layer189 = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1777932024:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1818391802:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1940760427:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 1991897370:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 2000845012:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 2047704898:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 2115768711:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            case 2144015272:
                tL_messageActionGiftCode_layer189 = new gac();
                break;
            default:
                tL_messageActionGiftCode_layer189 = null;
                break;
        }
        return (gac) TLObject.TLdeserialize("MessageAction", tL_messageActionGiftCode_layer189, inputSerializedData, i, z);
    }
}
