package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class t5d extends TLObject {
    public jsb high;
    public jsb low;
    public jsb medium;

    @Override
    public final String getName() {
        return "account.autoDownloadSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.low = jsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.medium = jsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.high = jsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674235686);
        this.low.serializeToStream(outputSerializedData);
        this.medium.serializeToStream(outputSerializedData);
        this.high.serializeToStream(outputSerializedData);
    }
}
