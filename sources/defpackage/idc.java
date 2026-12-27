package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class idc extends x9c {
    public TLRPC.Peer peer;
    public TLRPC.Reaction reaction;
    public int story_id;

    @Override
    public final String getName() {
        return "updateNewStoryReaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.story_id = inputSerializedData.readInt32(z);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(405070859);
        outputSerializedData.writeInt32(this.story_id);
        this.peer.serializeToStream(outputSerializedData);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
