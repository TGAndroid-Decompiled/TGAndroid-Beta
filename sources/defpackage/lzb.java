package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class lzb extends TLObject {
    public static lzb a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (lzb) TLObject.TLdeserialize("InputAiComposeTone", tLObject, inputSerializedData, i, z);
    }
}
