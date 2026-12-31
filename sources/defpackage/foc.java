package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class foc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static foc a(InputSerializedData inputSerializedData, int i, boolean z) {
        foc focVar;
        if (i != -1564789301) {
            if (i != -58224696) {
                focVar = null;
            } else {
                focVar = new foc();
            }
        } else {
            focVar = new foc();
            focVar.library_versions = new ArrayList<>();
        }
        return (foc) TLObject.TLdeserialize("PhoneCallProtocol", focVar, inputSerializedData, i, z);
    }
}
