package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class v2c extends TLObject {
    public String address;
    public k1c file;
    public String first_name;
    public int flags;
    public boolean force_file;
    public a2c geo_point;
    public int heading;
    public String last_name;
    public boolean live_photo;
    public String mime_type;
    public boolean nosound_video;
    public int period;
    public String phone_number;
    public String provider;
    public int proximity_notification_radius;
    public boolean spoiler;
    public boolean stopped;
    public k1c thumb;
    public String title;
    public int ttl_seconds;
    public String vcard;
    public String venue_id;
    public String venue_type;
    public c1c video;
    public w4c video_cover;
    public int video_timestamp;
    public ArrayList<c1c> stickers = new ArrayList<>();
    public ArrayList<jvb> attributes = new ArrayList<>();

    public static v2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject i3cVar;
        switch (i) {
            case -2009448184:
                i3cVar = new i3c();
                break;
            case -1979852936:
                i3cVar = new v2c();
                break;
            case -1771768449:
                i3cVar = new v2c();
                break;
            case -1759532989:
                i3cVar = new w2c((byte) 1);
                break;
            case -1614454818:
                i3cVar = new v2c();
                break;
            case -1468646731:
                i3cVar = new v2c();
                break;
            case -1436147773:
                i3cVar = new d3c();
                break;
            case -1279654347:
                i3cVar = new v2c();
                break;
            case -1052959727:
                i3cVar = new w2c((byte) 3);
                break;
            case -1038383031:
                i3cVar = new v2c();
                break;
            case -1005571194:
                i3cVar = new d3c();
                break;
            case -750828557:
                i3cVar = new v2c();
                break;
            case -475053004:
                i3cVar = new v2c();
                break;
            case -440664550:
                i3cVar = new v2c();
                break;
            case -428884101:
                i3cVar = new v2c();
                break;
            case -207018934:
                i3cVar = new v2c();
                break;
            case -122978821:
                i3cVar = new w2c((byte) 0);
                break;
            case -104578748:
                i3cVar = new w2c((byte) 2);
                break;
            case 58495792:
                i3cVar = new v2c();
                break;
            case 261416433:
                i3cVar = new i3c();
                break;
            case 1080028941:
                i3cVar = new v2c();
                break;
            case 1157021774:
                i3cVar = new v2c();
                break;
            case 2006319353:
                i3cVar = new v2c();
                break;
            case 2089114805:
                i3cVar = new v2c();
                break;
            case 2105767386:
                i3cVar = new v2c();
                break;
            default:
                i3cVar = null;
                break;
        }
        return (v2c) TLObject.TLdeserialize("InputMedia", i3cVar, inputSerializedData, i, z);
    }
}
