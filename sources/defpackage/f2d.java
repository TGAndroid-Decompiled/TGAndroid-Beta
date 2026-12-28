package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class f2d extends TLObject {
    public long access_hash;
    public ArrayList<TLRPC.DocumentAttribute> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static f2d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_webDocument_layer81;
        if (i != -971322408) {
            if (i != -104284986) {
                if (i != 475467473) {
                    tL_webDocument_layer81 = null;
                } else {
                    tL_webDocument_layer81 = new f2d();
                }
            } else {
                tL_webDocument_layer81 = new f2d();
            }
        } else {
            tL_webDocument_layer81 = new TLRPC.TL_webDocument_layer81();
        }
        return (f2d) TLObject.TLdeserialize("WebDocument", tL_webDocument_layer81, inputSerializedData, i, z);
    }
}
