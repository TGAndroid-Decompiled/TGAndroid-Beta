package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class btb extends TLObject {
    public String address;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String first_name;
    public k3c geo;
    public int heading;
    public boolean invert_media;
    public String last_name;
    public String message;
    public boolean no_webpage;
    public int period;
    public String phone_number;
    public String provider;
    public int proximity_notification_radius;
    public TLRPC.ReplyMarkup reply_markup;
    public qoc rich_message;
    public String title;
    public String vcard;
    public String venue_id;
    public String venue_type;

    public static btb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject btbVar;
        switch (i) {
            case -2137335386:
                btbVar = new btb();
                break;
            case -1970903652:
                btbVar = new btb();
                break;
            case -1937807902:
                btbVar = new btb();
                break;
            case -1222451611:
                btbVar = new btb();
                break;
            case -1163823052:
                btbVar = new btb();
                break;
            case 85477117:
                btbVar = new btb();
                break;
            case 174161531:
                btbVar = new btb();
                break;
            case 175419739:
                btbVar = new TLRPC.TL_botInlineMessageMediaAuto_layer74();
                break;
            case 416402882:
                btbVar = new btb();
                break;
            case 894081801:
                btbVar = new btb();
                break;
            case 904770772:
                btbVar = new TLRPC.TL_botInlineMessageMediaContact_layer81();
                break;
            case 982505656:
                btbVar = new btb();
                break;
            case 1130767150:
                btbVar = new TLRPC.TL_botInlineMessageMediaVenue_layer77();
                break;
            case 1984755728:
                btbVar = new btb();
                break;
            default:
                btbVar = null;
                break;
        }
        return (btb) TLObject.TLdeserialize("BotInlineMessage", btbVar, inputSerializedData, i, z);
    }
}
