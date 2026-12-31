package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rjc extends TLObject {
    @Override
    public final String getName() {
        return "null";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1450380236);
    }
}
