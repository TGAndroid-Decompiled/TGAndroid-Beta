package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class i4c extends TLObject {
    public static i4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case 125026432:
                tLObject = new TLObject();
                break;
            case 235681199:
                tLObject = new TLObject();
                break;
            case 530584407:
                tLObject = new TLObject();
                break;
            case 535407039:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (i4c) TLObject.TLdeserialize("InputAiComposeTone", tLObject, inputSerializedData, i, z);
    }
}
