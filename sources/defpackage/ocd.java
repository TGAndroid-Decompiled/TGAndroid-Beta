package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ocd extends TLObject {
    public long access_hash;
    public ArrayList<jvb> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static ocd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ocd ocdVar;
        if (i != -971322408) {
            if (i != -104284986) {
                if (i != 475467473) {
                    ocdVar = null;
                } else {
                    ocdVar = new ocd();
                }
            } else {
                ocdVar = new ocd();
            }
        } else {
            ocdVar = new ocd();
        }
        return (ocd) TLObject.TLdeserialize("WebDocument", ocdVar, inputSerializedData, i, z);
    }
}
