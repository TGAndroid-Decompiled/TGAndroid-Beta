package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gpc extends TLObject {
    public static final int a = 0;
    public hpc attribute;
    public int count;

    @Override
    public final String getName() {
        return "starGiftAttributeCounter";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (readInt32 != 520210263) {
            if (readInt32 != 1219145276) {
                if (readInt32 != 1242965043) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        this.attribute = (hpc) TLObject.TLdeserialize("StarGiftAttributeId", tLObject, inputSerializedData, readInt32, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(783398488);
        this.attribute.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
