package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class hqb extends cqb {
    @Override
    public final String getName() {
        return "channelParticipantsSearch";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.q = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(106343499);
        outputSerializedData.writeString(this.q);
    }
}
