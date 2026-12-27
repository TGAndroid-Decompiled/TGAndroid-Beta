package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h3c extends TLObject {
    public int date;
    public int id;
    public TLRPC.Peer peer;

    public static h3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1348066419 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (h3c) TLObject.TLdeserialize("feedPosition", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feedPosition";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1348066419);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
