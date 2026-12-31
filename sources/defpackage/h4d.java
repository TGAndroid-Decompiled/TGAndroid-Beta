package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h4d extends a2d {
    public int msg_id;
    public bnc peer;

    @Override
    public final String getName() {
        return "updateGeoLiveViewed";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027964103);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
