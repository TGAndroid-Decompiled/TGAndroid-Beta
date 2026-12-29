package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class j4c extends i4c {
    public String tone;

    @Override
    public final String getName() {
        return "inputAiComposeToneDefault";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tone = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(535407039);
        outputSerializedData.writeString(this.tone);
    }
}
