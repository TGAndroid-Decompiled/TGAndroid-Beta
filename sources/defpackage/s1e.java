package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s1e extends TLMethod {
    public int version;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1567563288 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (kdc) TLObject.TLdeserialize("mapIndex", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getMapIndex";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1230682608);
        outputSerializedData.writeInt32(this.version);
    }
}
