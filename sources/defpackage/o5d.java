package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class o5d extends a2d {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    private int flags;
    public bnc peer_id;

    @Override
    public final String getName() {
        return "updatePeerBlocked";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, 2);
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-337610926);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.blocked_my_stories_from);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer_id.serializeToStream(outputSerializedData);
    }
}
