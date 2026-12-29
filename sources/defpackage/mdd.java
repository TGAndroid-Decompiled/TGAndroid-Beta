package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mdd extends ldd {
    public y1d updates;

    @Override
    public final String getName() {
        return "messages.chatInviteJoinResultOk";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = y1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1146512295);
        this.updates.serializeToStream(outputSerializedData);
    }
}
