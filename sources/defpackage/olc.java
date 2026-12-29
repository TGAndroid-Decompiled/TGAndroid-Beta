package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class olc extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<dmc> connections = new ArrayList<>();
    public d0c custom_parameters;
    public int date;
    public byte[] g_a_hash;
    public byte[] g_a_or_b;
    public byte[] g_b;
    public long id;
    public long key_fingerprint;
    public boolean need_debug;
    public boolean need_rating;
    public boolean p2p_allowed;
    public long participant_id;
    public ulc protocol;
    public plc reason;
    public int receive_date;
    public boolean video;

    public static olc a(InputSerializedData inputSerializedData, int i, boolean z) {
        olc olcVar;
        switch (i) {
            case -1770029977:
                olcVar = new olc();
                break;
            case -987599081:
                olcVar = new olc();
                break;
            case 347139340:
                olcVar = new olc();
                break;
            case 810769141:
                olcVar = new olc();
                break;
            case 912311057:
                olcVar = new olc();
                break;
            case 1355435489:
                olcVar = new olc();
                break;
            case 1399245077:
                olcVar = new olc();
                break;
            default:
                olcVar = null;
                break;
        }
        return (olc) TLObject.TLdeserialize("PhoneCall", olcVar, inputSerializedData, i, z);
    }
}
