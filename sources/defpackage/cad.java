package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class cad extends TLObject {
    public ArrayList<cqb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static cad a(InputSerializedData inputSerializedData, int i, boolean z) {
        cad cadVar;
        if (i != -1109696146) {
            if (i != -772957605) {
                cadVar = null;
            } else {
                cadVar = new cad();
            }
        } else {
            cadVar = new cad();
        }
        return (cad) TLObject.TLdeserialize("messages.AvailableEffects", cadVar, inputSerializedData, i, z);
    }
}
