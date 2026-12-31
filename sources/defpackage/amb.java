package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class amb extends TLObject {
    public String address;
    public ArrayList<fec> entities = new ArrayList<>();
    public String first_name;
    public lyb geo;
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
    public trc rich_message;
    public String title;
    public String vcard;
    public String venue_id;
    public String venue_type;

    public static amb a(InputSerializedData inputSerializedData, int i, boolean z) {
        amb ambVar;
        amb ambVar2;
        switch (i) {
            case -2137335386:
                ambVar = new amb();
                break;
            case -1970903652:
                ambVar = new amb();
                break;
            case -1937807902:
                ambVar = new amb();
                break;
            case -1222451611:
                ambVar = new amb();
                break;
            case -1163823052:
                ambVar = new amb();
                break;
            case 85477117:
                ambVar = new amb();
                break;
            case 174161531:
                ambVar = new amb();
                break;
            case 175419739:
                ambVar = new amb();
                break;
            case 416402882:
                ambVar = new amb();
                break;
            case 894081801:
                ambVar = new amb();
                break;
            case 904770772:
                ambVar2 = new amb();
                ambVar2.vcard = "";
                ambVar = ambVar2;
                break;
            case 982505656:
                ambVar = new amb();
                break;
            case 1130767150:
                ambVar2 = new amb();
                ambVar2.venue_type = "";
                ambVar = ambVar2;
                break;
            case 1984755728:
                ambVar = new amb();
                break;
            default:
                ambVar = null;
                break;
        }
        return (amb) TLObject.TLdeserialize("BotInlineMessage", ambVar, inputSerializedData, i, z);
    }
}
