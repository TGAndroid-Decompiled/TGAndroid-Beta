package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class l2c extends TLObject {
    public String data;

    public static l2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (2104790276 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (l2c) TLObject.TLdeserialize("dataJSON", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "dataJSON";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.data = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2104790276);
        outputSerializedData.writeString(this.data);
    }
}
