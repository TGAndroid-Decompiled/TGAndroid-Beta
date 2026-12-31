package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class eod extends TLObject {
    public static eod a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1334846497) {
            if (i != -352454890) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.reactions = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (eod) TLObject.TLdeserialize("messages.Reactions", tLObject, inputSerializedData, i, z);
    }
}
