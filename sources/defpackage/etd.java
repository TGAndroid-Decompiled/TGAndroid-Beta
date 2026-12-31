package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class etd extends btd {
    private int flags;
    public String state;
    public b0d stealth_mode;

    @Override
    public final String getName() {
        return "stories.allStoriesNotModified";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.state = inputSerializedData.readString(z);
        this.stealth_mode = b0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(291044926);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.state);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
