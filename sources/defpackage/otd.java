package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class otd extends TLObject {
    public nub response;

    @Override
    public final String getName() {
        return "toncenter.apiResponse";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.response = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1399980519);
        this.response.serializeToStream(outputSerializedData);
    }
}
