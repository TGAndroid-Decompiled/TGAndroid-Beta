package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t9c extends TLObject {
    public static final int a = 0;
    public TLRPC.Peer peer;
    public double rating;

    @Override
    public final String getName() {
        return "topPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rating = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-305282981);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeDouble(this.rating);
    }
}
