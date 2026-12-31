package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ikb extends TLObject {
    public long emoji_id;
    public String title;

    public static ikb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1683135468) {
            if (i != -805945687) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (ikb) TLObject.TLdeserialize("AiComposeTone", tLObject, inputSerializedData, i, z);
    }
}
