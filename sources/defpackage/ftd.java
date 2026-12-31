package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ftd extends TLObject {
    public int count_remains;

    @Override
    public final String getName() {
        return "stories.canSendStoryCount";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count_remains = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1014513586);
        outputSerializedData.writeInt32(this.count_remains);
    }
}
