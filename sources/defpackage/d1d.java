package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class d1d extends rvc {
    public ouc stealth_mode;

    @Override
    public final String getName() {
        return "updateStoriesStealthMode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stealth_mode = ouc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(738741697);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
