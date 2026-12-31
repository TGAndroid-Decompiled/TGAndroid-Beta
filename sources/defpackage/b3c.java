package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class b3c extends v2c {
    public x1c id;

    @Override
    public final String getName() {
        return "inputMediaGame";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (readInt32 != -1020139510) {
            if (readInt32 != 53231223) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        this.id = (x1c) TLObject.TLdeserialize("InputGame", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-750828557);
        this.id.serializeToStream(outputSerializedData);
    }
}
