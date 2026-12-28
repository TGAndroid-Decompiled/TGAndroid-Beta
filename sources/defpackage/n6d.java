package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class n6d extends l6d {
    @Override
    public final String getName() {
        return "channels.channelParticipantsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-266911767);
    }
}
