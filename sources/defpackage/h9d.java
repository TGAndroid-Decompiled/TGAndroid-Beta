package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class h9d extends f9d {
    @Override
    public final String getName() {
        return "channels.channelParticipantsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-266911767);
    }
}
