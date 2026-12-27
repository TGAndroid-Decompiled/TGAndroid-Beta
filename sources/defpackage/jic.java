package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jic extends TLObject {
    public l2c options;

    @Override
    public final String getName() {
        return "auth.passkeyLoginOptions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.options = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-503089271);
        this.options.serializeToStream(outputSerializedData);
    }
}
