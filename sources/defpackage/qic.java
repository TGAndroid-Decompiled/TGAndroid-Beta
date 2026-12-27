package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qic extends oic {
    @Override
    public final String getName() {
        return "channels.channelParticipantsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-266911767);
    }
}
