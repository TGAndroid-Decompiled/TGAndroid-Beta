package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class sad extends rad {
    public ezc updates;

    @Override
    public final String getName() {
        return "messages.chatInviteJoinResultOk";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1146512295);
        this.updates.serializeToStream(outputSerializedData);
    }
}
