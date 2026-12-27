package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i2c extends TLObject {
    public static final int a = 0;
    public int date;
    private int flags;
    public TLRPC.Peer peer;
    public long requested_by;
    public boolean visible;

    @Override
    public final String getName() {
        return "communityPeerRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.visible = TLObject.hasFlag(readInt32, 1);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requested_by = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2078997125);
        int flag = TLObject.setFlag(this.flags, 1, this.visible);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.requested_by);
        outputSerializedData.writeInt32(this.date);
    }
}
