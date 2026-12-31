package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class p0d extends o0d {
    public int date;
    public qqc reaction;

    @Override
    public final String getName() {
        return "storyReaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1620104917);
        this.peer_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
