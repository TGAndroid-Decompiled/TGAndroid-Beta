package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class amd extends TLObject {
    public trc result;

    @Override
    public final String getName() {
        return "messages.composedRichMessageWithAI";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.result = trc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1279604680);
        this.result.serializeToStream(outputSerializedData);
    }
}
