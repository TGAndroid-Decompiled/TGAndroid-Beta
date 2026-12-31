package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class cld extends TLObject {
    public ArrayList<alb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static cld a(InputSerializedData inputSerializedData, int i, boolean z) {
        cld cldVar;
        if (i != -1109696146) {
            if (i != -772957605) {
                cldVar = null;
            } else {
                cldVar = new cld();
            }
        } else {
            cldVar = new cld();
        }
        return (cld) TLObject.TLdeserialize("messages.AvailableEffects", cldVar, inputSerializedData, i, z);
    }
}
