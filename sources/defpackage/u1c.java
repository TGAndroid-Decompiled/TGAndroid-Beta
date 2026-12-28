package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class u1c extends r1c {
    public String custom_prompt;

    @Override
    public final String getName() {
        return "inputAiComposeToneSingleUse";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.custom_prompt = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(235681199);
        outputSerializedData.writeString(this.custom_prompt);
    }
}
