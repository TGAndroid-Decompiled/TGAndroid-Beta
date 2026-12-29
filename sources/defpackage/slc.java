package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class slc extends plc {
    @Override
    public final String getName() {
        return "phoneCallDiscardReasonMigrateConferenceCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1615072777);
        outputSerializedData.writeString(this.slug);
    }
}
