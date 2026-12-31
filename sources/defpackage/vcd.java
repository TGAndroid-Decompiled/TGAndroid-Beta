package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vcd extends ucd {
    public long emoji_id;

    @Override
    public final String getName() {
        return "webPageAttributeAiComposeTone";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoji_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2005007896);
        outputSerializedData.writeInt64(this.emoji_id);
    }
}
