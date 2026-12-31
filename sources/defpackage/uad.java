package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uad extends TLObject {
    public hrc rect;

    @Override
    public final String getName() {
        return "videoMessageMappedTrack";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (767576119 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.rect = (hrc) TLObject.TLdeserialize("rect", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-973837270);
        this.rect.serializeToStream(outputSerializedData);
    }
}
