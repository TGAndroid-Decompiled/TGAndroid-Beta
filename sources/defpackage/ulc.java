package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_phone;
public abstract class ulc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static ulc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_phoneCallProtocol_layer110;
        if (i != -1564789301) {
            if (i != -58224696) {
                tL_phoneCallProtocol_layer110 = null;
            } else {
                tL_phoneCallProtocol_layer110 = new ulc();
            }
        } else {
            tL_phoneCallProtocol_layer110 = new TL_phone.TL_phoneCallProtocol_layer110();
        }
        return (ulc) TLObject.TLdeserialize("PhoneCallProtocol", tL_phoneCallProtocol_layer110, inputSerializedData, i, z);
    }
}
