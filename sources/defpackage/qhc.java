package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class qhc extends phc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ubi.b(inputSerializedData.readInt64(z));
        this.story_id = inputSerializedData.readInt32(z);
    }
}
