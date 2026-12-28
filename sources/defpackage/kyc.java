package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class kyc extends zsc {
    public wrc stealth_mode;

    @Override
    public final String getName() {
        return "updateStoriesStealthMode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stealth_mode = wrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(738741697);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
