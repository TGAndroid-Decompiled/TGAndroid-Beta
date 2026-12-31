package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class r5d extends a2d {
    public bnc peer;
    public nnc settings;

    @Override
    public final String getName() {
        return "updatePeerSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1786671974);
        this.peer.serializeToStream(outputSerializedData);
        this.settings.serializeToStream(outputSerializedData);
    }
}
