package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stories;
public final class ifc extends x9c {
    public TL_stories.TL_storiesStealthMode stealth_mode;

    @Override
    public final String getName() {
        return "updateStoriesStealthMode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stealth_mode = TL_stories.TL_storiesStealthMode.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(738741697);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
